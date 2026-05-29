package pages;

import androidx.test.espresso.ViewInteraction;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import com.atiurin.sampleapp.R;

public class MainPage {
    // მთავარი გვერდის toolbar
    public ViewInteraction mainToolbar = onView(withId(R.id.toolbar));

    // დინამიური მეთოდი მეგობრის სახელიტ მოსაძებნად (ამ პროექტში ტექსტის ID არის tv_name)
    public ViewInteraction getFriendElement(String friendName) {
        return onView(allOf(withId(R.id.tv_name), withText(friendName)));
    }
}