package com.bashar.downloader;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(15, 17, 23);
    private final int card = Color.rgb(27, 30, 39);
    private final int gold = Color.rgb(232, 184, 75);
    private EditText urlInput;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildScreen();
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(28), dp(20), dp(24));
        page.setBackgroundColor(bg);
        scroll.addView(page);

        TextView brand = text("BASHAR", 13, gold, true);
        page.addView(brand);
        TextView title = text("Downloader", 30, Color.WHITE, true);
        LinearLayout.LayoutParams titleLp = params(-2,-2);
        titleLp.topMargin = dp(3);
        page.addView(title,titleLp);
        TextView subtitle = text("حمّل ملفات الفيديو المباشرة بسهولة",14,0xFFB8BBC5,false);
        LinearLayout.LayoutParams subLp=params(-2,-2); subLp.topMargin=dp(5); page.addView(subtitle,subLp);

        LinearLayout platforms = new LinearLayout(this);
        platforms.setOrientation(LinearLayout.VERTICAL);
        platforms.setPadding(dp(14),dp(14),dp(14),dp(14));
        platforms.setBackground(round(card,18));
        LinearLayout.LayoutParams pLp=params(-1,-2); pLp.topMargin=dp(24); page.addView(platforms,pLp);
        platforms.addView(text("اختر المنصة",17,Color.WHITE,true));
        addPlatform(platforms,"TikTok","https://www.tiktok.com/");
        addPlatform(platforms,"Instagram","https://www.instagram.com/");
        addPlatform(platforms,"Facebook","https://www.facebook.com/");
        addPlatform(platforms,"YouTube","https://www.youtube.com/");

        LinearLayout downloadCard = new LinearLayout(this);
        downloadCard.setOrientation(LinearLayout.VERTICAL);
        downloadCard.setPadding(dp(14),dp(16),dp(14),dp(16));
        downloadCard.setBackground(round(card,18));
        LinearLayout.LayoutParams dLp=params(-1,-2); dLp.topMargin=dp(16); page.addView(downloadCard,dLp);
        downloadCard.addView(text("رابط التحميل",17,Color.WHITE,true));
        urlInput = new EditText(this);
        urlInput.setSingleLine(true);
        urlInput.setTextColor(Color.WHITE);
        urlInput.setHintTextColor(0xFF9296A2);
        urlInput.setHint("https://example.com/video.mp4");
        urlInput.setTextSize(14);
        urlInput.setPadding(dp(12),0,dp(12),0);
        urlInput.setBackground(round(0xFF202430,12));
        LinearLayout.LayoutParams inputLp=params(-1,dp(50)); inputLp.topMargin=dp(12); downloadCard.addView(urlInput,inputLp);

        Button download = button("تنزيل الرابط المباشر");
        LinearLayout.LayoutParams bLp=params(-1,dp(48)); bLp.topMargin=dp(12); downloadCard.addView(download,bLp);
        download.setOnClickListener(v -> startDownload());

        TextView note=text("ملاحظة: روابط صفحات التواصل ليست روابط ملفات مباشرة. استخدم رابط ملف يسمح الموقع بتنزيله، أو افتح المنصة من الأزرار أعلاه.",12,0xFFB8BBC5,false);
        LinearLayout.LayoutParams noteLp=params(-1,-2); noteLp.topMargin=dp(12); downloadCard.addView(note,noteLp);

        LinearLayout developer = new LinearLayout(this);
        developer.setOrientation(LinearLayout.VERTICAL);
        developer.setGravity(Gravity.CENTER);
        developer.setPadding(dp(14),dp(16),dp(14),dp(16));
        developer.setBackground(round(card,18));
        LinearLayout.LayoutParams devLp=params(-1,-2); devLp.topMargin=dp(18); page.addView(developer,devLp);
        developer.addView(text("اسم المطور",12,0xFFB8BBC5,true));
        TextView devName=text("برمجة BASHAR",18,gold,true);
        LinearLayout.LayoutParams nameLp=params(-2,-2); nameLp.topMargin=dp(4); developer.addView(devName,nameLp);
        TextView contact=text("تواصل معنا",14,Color.WHITE,true);
        LinearLayout.LayoutParams cLp=params(-2,-2); cLp.topMargin=dp(16); developer.addView(contact,cLp);
        Button wa=button("عبر واتساب");
        LinearLayout.LayoutParams waLp=params(-1,dp(44)); waLp.topMargin=dp(10); developer.addView(wa,waLp);
        wa.setOnClickListener(v -> open("https://wa.me/967773332124"));
        Button insta=button("انستا");
        LinearLayout.LayoutParams inLp=params(-1,dp(44)); inLp.topMargin=dp(8); developer.addView(insta,inLp);
        insta.setOnClickListener(v -> open("https://www.instagram.com/sjn5t?gwpx=OTA0N2N1c250dGU3"));

        setContentView(scroll);
    }

    private void addPlatform(LinearLayout parent,String name,String link) {
        Button b=button(name+"  •  فتح المنصة");
        LinearLayout.LayoutParams lp=params(-1,dp(44)); lp.topMargin=dp(9); parent.addView(b,lp);
        b.setOnClickListener(v -> open(link));
    }

    private void startDownload() {
        String value=urlInput.getText().toString().trim();
        if (value.isEmpty()) { toast("أدخل رابطًا أولاً"); return; }
        Uri uri;
        try { uri=Uri.parse(value); } catch(Exception e) { toast("الرابط غير صحيح"); return; }
        String scheme=uri.getScheme();
        if (scheme==null || !(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https")) || uri.getHost()==null) {
            toast("أدخل رابط HTTP أو HTTPS صحيحًا"); return;
        }
        try {
            DownloadManager.Request request=new DownloadManager.Request(uri);
            request.setTitle("BASHAR Downloader");
            request.setDescription("جارٍ تنزيل الملف");
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, safeName(uri));
            DownloadManager manager=(DownloadManager)getSystemService(DOWNLOAD_SERVICE);
            manager.enqueue(request);
            ((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE))
                    .hideSoftInputFromWindow(urlInput.getWindowToken(),0);
            toast("بدأ التنزيل. تحقق من إشعارات الجهاز.");
        } catch(Exception e) { toast("تعذر بدء التنزيل لهذا الرابط"); }
    }

    private String safeName(Uri uri) {
        String last=uri.getLastPathSegment();
        if (last==null || last.trim().isEmpty() || !last.contains(".")) last="bashar_download_"+System.currentTimeMillis()+".mp4";
        return last.replaceAll("[^a-zA-Z0-9._-]","_");
    }

    private void open(String link) {
        try { startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(link))); }
        catch(Exception e) { toast("تعذر فتح الرابط"); }
    }
    private void toast(String s) { Toast.makeText(this,s,Toast.LENGTH_LONG).show(); }
    private Button button(String label) {
        Button b=new Button(this); b.setText(label); b.setTextColor(Color.BLACK);
        b.setTextSize(14); b.setAllCaps(false); b.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        b.setBackground(round(gold,14)); return b;
    }
    private TextView text(String value,int size,int color,boolean bold) {
        TextView t=new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if(bold) t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return t;
    }
    private GradientDrawable round(int color,int radius) {
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    private LinearLayout.LayoutParams params(int w,int h) { return new LinearLayout.LayoutParams(w,h); }
    private int dp(int v) { return (int)(v*getResources().getDisplayMetrics().density+0.5f); }
}
