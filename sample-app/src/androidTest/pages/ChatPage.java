package pages;

import androidx.test.espresso.ViewInteraction;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import com.atiurin.sampleapp.R;

public class ChatPage {
    // ჩატის ზედა პანელი, სადაც მეგობრის სახელი წერია
    public ViewInteraction chatHeaderTitle = onView(withId(R.id.toolbar));
    // ტექსტის შესაყვანი ველი (ამ პროექტში ქვია et_message)
    public ViewInteraction messageInputField = onView(withId(R.id.et_message));
    // გაგზავნის ღილაკი (btn_send)
    public ViewInteraction sendButton = onView(withId(R.id.btn_send));

    // გაგზავნილი მესიჯის ლოკატორი ტექსტის მიხედვით (tv_message)
    public ViewInteraction getSentMessage(String messageText) {
        return onView(allOf(withId(R.id.tv_message), withText(messageText)));
    }
}