package tr.com.sinavyayinlari.sinavdigitalai;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends Activity {
    private static final String AI_NAME = "SINAV DIGITAL AI";
    private static final String CREATOR = "sınav yayınları";
    private static final String CREATED_AT = "Ankara/Turkey";
    private static final int SINAV_BLUE = Color.rgb(0, 84, 159);
    private static final int SINAV_RED = Color.rgb(243, 11, 11);

    private final Handler handler = new Handler();
    private LinearLayout chatList;
    private ScrollView chatScroll;
    private EditText input;

    private static final Map<Integer, String> CURRICULUM = new LinkedHashMap<>();

    static {
        CURRICULUM.put(1, "Türkçe, Matematik, Hayat Bilgisi, Görsel Sanatlar, Müzik, Beden Eğitimi ve Oyun, İngilizce");
        CURRICULUM.put(2, "Türkçe, Matematik, Hayat Bilgisi, Görsel Sanatlar, Müzik, Beden Eğitimi ve Oyun, İngilizce");
        CURRICULUM.put(3, "Türkçe, Matematik, Hayat Bilgisi, Fen Bilimleri, Görsel Sanatlar, Müzik, Beden Eğitimi ve Oyun, İngilizce");
        CURRICULUM.put(4, "Türkçe, Matematik, Fen Bilimleri, Sosyal Bilgiler, Din Kültürü ve Ahlak Bilgisi, İnsan Hakları Yurttaşlık ve Demokrasi, Görsel Sanatlar, Müzik, Beden Eğitimi ve Oyun, İngilizce");
        CURRICULUM.put(5, "Türkçe, Matematik, Fen Bilimleri, Sosyal Bilgiler, Din Kültürü ve Ahlak Bilgisi, İngilizce, Bilişim Teknolojileri ve Yazılım, Görsel Sanatlar, Müzik, Beden Eğitimi ve Spor");
        CURRICULUM.put(6, "Türkçe, Matematik, Fen Bilimleri, Sosyal Bilgiler, Din Kültürü ve Ahlak Bilgisi, İngilizce, Bilişim Teknolojileri ve Yazılım, Görsel Sanatlar, Müzik, Beden Eğitimi ve Spor");
        CURRICULUM.put(7, "Türkçe, Matematik, Fen Bilimleri, Sosyal Bilgiler, Din Kültürü ve Ahlak Bilgisi, İngilizce, Teknoloji ve Tasarım, Görsel Sanatlar, Müzik, Beden Eğitimi ve Spor");
        CURRICULUM.put(8, "Türkçe, Matematik, Fen Bilimleri, T.C. İnkılap Tarihi ve Atatürkçülük, Din Kültürü ve Ahlak Bilgisi, İngilizce, Teknoloji ve Tasarım, Görsel Sanatlar, Müzik, Beden Eğitimi ve Spor");
        CURRICULUM.put(9, "Türk Dili ve Edebiyatı, Matematik, Fizik, Kimya, Biyoloji, Tarih, Coğrafya, Din Kültürü ve Ahlak Bilgisi, İngilizce, Almanca/ikinci yabancı dil, Beden Eğitimi ve Spor, Görsel Sanatlar/Müzik");
        CURRICULUM.put(10, "Türk Dili ve Edebiyatı, Matematik, Geometri, Fizik, Kimya, Biyoloji, Tarih, Coğrafya, Felsefe, Din Kültürü ve Ahlak Bilgisi, İngilizce, ikinci yabancı dil");
        CURRICULUM.put(11, "Türk Dili ve Edebiyatı, Matematik, Geometri, Fizik, Kimya, Biyoloji, Tarih, Coğrafya, Felsefe, Din Kültürü ve Ahlak Bilgisi, İngilizce, seçmeli alan dersleri");
        CURRICULUM.put(12, "Türk Dili ve Edebiyatı, Matematik, Geometri, Fizik, Kimya, Biyoloji, T.C. İnkılap Tarihi ve Atatürkçülük, Felsefe grubu, İngilizce, üniversite hazırlık ve seçmeli alan dersleri");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showStartupScreen();
        handler.postDelayed(this::showChatScreen, 1200);
    }

    private void showStartupScreen() {
        LinearLayout startup = new LinearLayout(this);
        startup.setOrientation(LinearLayout.VERTICAL);
        startup.setGravity(Gravity.CENTER);
        startup.setPadding(dp(24), dp(24), dp(24), dp(24));
        startup.setBackgroundColor(Color.WHITE);

        ImageView logo = new ImageView(this);
        logo.setImageResource(getResources().getIdentifier("sinav_logo", "drawable", getPackageName()));
        startup.addView(logo, new LinearLayout.LayoutParams(dp(220), dp(220)));

        TextView title = text(AI_NAME, 28, SINAV_RED, true);
        title.setGravity(Gravity.CENTER);
        startup.addView(title);

        TextView subtitle = text("by sınav yayınları • Ankara/Turkey", 16, SINAV_BLUE, false);
        subtitle.setGravity(Gravity.CENTER);
        startup.addView(subtitle);

        setContentView(startup);
    }

    private void showChatScreen() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(247, 250, 255));

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(14), dp(12), dp(14), dp(12));
        header.setBackgroundColor(Color.WHITE);

        ImageView logo = new ImageView(this);
        logo.setImageResource(getResources().getIdentifier("sinav_logo", "drawable", getPackageName()));
        header.addView(logo, new LinearLayout.LayoutParams(dp(58), dp(58)));

        LinearLayout titleBox = new LinearLayout(this);
        titleBox.setOrientation(LinearLayout.VERTICAL);
        titleBox.setPadding(dp(10), 0, 0, 0);
        titleBox.addView(text(AI_NAME, 20, SINAV_RED, true));
        titleBox.addView(text("Education, coding, OS, and multilingual assistant", 12, SINAV_BLUE, false));
        header.addView(titleBox, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
        root.addView(header);

        chatScroll = new ScrollView(this);
        chatList = new LinearLayout(this);
        chatList.setOrientation(LinearLayout.VERTICAL);
        chatList.setPadding(dp(12), dp(12), dp(12), dp(12));
        chatScroll.addView(chatList);
        root.addView(chatScroll, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));

        LinearLayout composer = new LinearLayout(this);
        composer.setPadding(dp(10), dp(8), dp(10), dp(10));
        composer.setGravity(Gravity.CENTER_VERTICAL);
        composer.setBackgroundColor(Color.WHITE);

        input = new EditText(this);
        input.setHint("Ask a class question, coding task, language help...");
        input.setSingleLine(false);
        input.setMinLines(1);
        input.setMaxLines(4);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        composer.addView(input, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));

        Button send = new Button(this);
        send.setText("Send");
        send.setTextColor(Color.WHITE);
        send.setBackgroundColor(SINAV_BLUE);
        send.setOnClickListener(view -> sendMessage());
        composer.addView(send, new LinearLayout.LayoutParams(dp(88), LinearLayout.LayoutParams.WRAP_CONTENT));
        root.addView(composer);

        setContentView(root);
        addBotMessage("Merhaba! Ben " + AI_NAME + ". " + CREATOR + " tarafından " + CREATED_AT + " konumunda oluşturulduğumu biliyorum. 1. sınıftan 12. sınıfa Türkiye dersleri, soru çözümü, kodlama, işletim sistemleri ve dünya dilleri için yardım edebilirim. Örnek: '8. sınıf dersleri', '12*(4+5) çöz', 'Python döngü yaz'.");
    }

    private void sendMessage() {
        String message = input.getText().toString().trim();
        if (message.isEmpty()) {
            return;
        }
        input.setText("");
        addUserMessage(message);
        addBotMessage(replyFor(message));
    }

    private String replyFor(String rawMessage) {
        String message = rawMessage.toLowerCase(new Locale("tr", "TR"));
        Integer grade = findGrade(message);
        if (mentionsIdentity(message)) {
            return "Benim adım " + AI_NAME + ". Yaratıcım " + CREATOR + "; oluşturulduğum yer " + CREATED_AT + ".";
        }
        if (grade != null) {
            return grade + ". sınıf için takip ettiğim ders alanları: " + CURRICULUM.get(grade) + ". Bana bu sınıftan bir konu veya problem yaz; adım adım çözerim.";
        }
        if (message.contains("kod") || message.contains("code") || message.contains("python") || message.contains("java") || message.contains("javascript") || message.contains("c++") || message.contains("operating system") || message.contains("işletim sistemi")) {
            return "Kodlama modundayım. Python, Java, JavaScript, C/C++, Kotlin, Swift, web, veri tabanı, algoritma ve işletim sistemi konularında yardımcı olurum. İstediğin dili, hedefi ve hatayı yazarsan örnek kod, açıklama ve test adımları veririm.";
        }
        String arithmetic = findArithmetic(rawMessage);
        if (!arithmetic.isEmpty()) {
            try {
                double result = new ArithmeticParser(arithmetic).parse();
                return "Matematik çözümü: " + arithmetic + " = " + new DecimalFormat("0.########").format(result) + ". İşlem önceliği: önce parantezler, sonra çarpma/bölme, sonra toplama/çıkarma.";
            } catch (IllegalArgumentException ignored) {
                return "Bu matematik ifadesini çözmek için daha net yazabilir misin? Örn: 12*(4+5) veya 3/4 + 2.";
            }
        }
        if (message.contains("translate") || message.contains("çevir") || message.contains("language") || message.contains("dil")) {
            return "Dil modundayım. Türkçe, İngilizce, Almanca, Fransızca, Arapça, İspanyolca ve diğer ülke dillerinde çeviri, açıklama, telaffuz ve yazma desteği verebilirim. Çevirmek istediğin metni ve hedef dili yaz.";
        }
        if (message.contains("problem") || message.contains("soru") || message.contains("çöz")) {
            return "Sorunu çözelim: sınıf seviyeni, ders adını ve sorunun tamamını yaz. Cevabı sadece sonuç olarak değil, sınav mantığıyla adım adım açıklayacağım.";
        }
        return "Hazırım. Bana 1-12. sınıf ders/kazanım sorusu, kodlama görevi, işletim sistemi konusu veya çeviri isteği yaz. Eğer istersen önce sınıfını söyle; ilgili Türkiye ders listesinden başlayalım.";
    }

    private boolean mentionsIdentity(String message) {
        return message.contains("adın") || message.contains("name") || message.contains("creator") || message.contains("yarat") || message.contains("kim yaptı") || message.contains("sınav yayınları") || message.contains("sinav yayinlari");
    }

    private Integer findGrade(String message) {
        for (int grade = 1; grade <= 12; grade++) {
            if (message.contains(grade + ". sınıf") || message.contains(grade + ".sinif") || message.contains(grade + ". sinif") || message.contains(grade + "th grade") || message.contains("grade " + grade) || message.contains(grade + " sınıf") || message.contains(grade + " sinif")) {
                return grade;
            }
        }
        return null;
    }

    private String findArithmetic(String message) {
        String candidate = message.replace(',', '.').replace('×', '*').replace('÷', '/');
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < candidate.length(); i++) {
            char c = candidate.charAt(i);
            if (Character.isDigit(c) || c == '+' || c == '-' || c == '*' || c == '/' || c == '.' || c == '(' || c == ')' || Character.isWhitespace(c)) {
                builder.append(c);
            }
        }
        String expression = builder.toString().trim();
        boolean hasOperator = expression.contains("+") || expression.contains("-") || expression.contains("*") || expression.contains("/");
        return hasOperator && expression.matches(".*\\d.*") ? expression : "";
    }

    private void addUserMessage(String message) {
        addBubble("You: " + message, Color.WHITE, Color.DKGRAY, Gravity.END);
    }

    private void addBotMessage(String message) {
        addBubble(AI_NAME + ": " + message, Color.rgb(232, 242, 255), SINAV_BLUE, Gravity.START);
    }

    private void addBubble(String message, int backgroundColor, int textColor, int gravity) {
        TextView bubble = text(message, 15, textColor, false);
        bubble.setPadding(dp(12), dp(10), dp(12), dp(10));
        bubble.setBackgroundColor(backgroundColor);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, dp(6), 0, dp(6));
        params.gravity = gravity;
        chatList.addView(bubble, params);
        chatScroll.post(() -> chatScroll.fullScroll(View.FOCUS_DOWN));
    }

    private TextView text(String value, int sp, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sp);
        view.setTextColor(color);
        if (bold) {
            view.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        }
        return view;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private static final class ArithmeticParser {
        private final String input;
        private int position;

        private ArithmeticParser(String input) {
            this.input = input;
        }

        private double parse() {
            double value = parseExpression();
            skipSpaces();
            if (position != input.length()) {
                throw new IllegalArgumentException("Unexpected character");
            }
            return value;
        }

        private double parseExpression() {
            double value = parseTerm();
            while (true) {
                skipSpaces();
                if (consume('+')) {
                    value += parseTerm();
                } else if (consume('-')) {
                    value -= parseTerm();
                } else {
                    return value;
                }
            }
        }

        private double parseTerm() {
            double value = parseFactor();
            while (true) {
                skipSpaces();
                if (consume('*')) {
                    value *= parseFactor();
                } else if (consume('/')) {
                    value /= parseFactor();
                } else {
                    return value;
                }
            }
        }

        private double parseFactor() {
            skipSpaces();
            if (consume('+')) {
                return parseFactor();
            }
            if (consume('-')) {
                return -parseFactor();
            }
            if (consume('(')) {
                double value = parseExpression();
                if (!consume(')')) {
                    throw new IllegalArgumentException("Missing parenthesis");
                }
                return value;
            }
            return parseNumber();
        }

        private double parseNumber() {
            skipSpaces();
            int start = position;
            while (position < input.length()) {
                char c = input.charAt(position);
                if (!Character.isDigit(c) && c != '.') {
                    break;
                }
                position++;
            }
            if (start == position) {
                throw new IllegalArgumentException("Missing number");
            }
            return Double.parseDouble(input.substring(start, position));
        }

        private boolean consume(char c) {
            skipSpaces();
            if (position < input.length() && input.charAt(position) == c) {
                position++;
                return true;
            }
            return false;
        }

        private void skipSpaces() {
            while (position < input.length() && Character.isWhitespace(input.charAt(position))) {
                position++;
            }
        }
    }
}
