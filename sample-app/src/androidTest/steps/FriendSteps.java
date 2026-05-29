package steps;

import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.contrib.RecyclerViewActions;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import pages.MainPage;
import pages.ChatPage;
import com.atiurin.sampleapp.R;

public class FriendSteps {

    private MainPage mainPage = new MainPage();
    private ChatPage chatPage = new ChatPage();

    // 1. სქროლის ნაბიჯი პარამეტრით (ამ პროექტში სიას ქვია recycler_view)
    public FriendSteps scrollToFriend(String friendName) {
        onView(withId(R.id.recycler_view))
                .perform(RecyclerViewActions.scrollTo(
                        hasDescendant(withText(friendName))
                ));
        return this;
    }

    // 2. ჩატის გახსნა პარამეტრით
    public FriendSteps openChatWithFriend(String friendName) {
        mainPage.getFriendElement(friendName).perform(ViewActions.click());
        return this;
    }

    // 3. მესიჯის გაგზავნა
    public FriendSteps sendMessage(String message) {
        chatPage.messageInputField.perform(ViewActions.typeText(message), ViewActions.closeSoftKeyboard());
        chatPage.sendButton.perform(ViewActions.click());
        return this;
    }
}