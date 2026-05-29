package tests;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import com.atiurin.sampleapp.activity.MainActivity;
import pages.MainPage;
import pages.ChatPage;
import steps.FriendSteps;

@RunWith(AndroidJUnit4.class)
public class FindFriendTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    private MainPage mainPage = new MainPage();
    private ChatPage chatPage = new ChatPage();
    private FriendSteps steps = new FriendSteps();

    @Test
    public void testFindFriendAndSendMessage() {
        String targetFriend = "Friend 17";
        String greetingMessage = "GAMARJOBA, Friend 17!";

        // 1. ვამოწმებთ, რომ მთავარი გვერდი ჩაიტვირთა
        mainPage.mainToolbar.check(ViewAssertions.matches(ViewMatchers.isDisplayed()));

        // 2. ვსქროლავ და ვხსნი ჩატს მეგობართან "Friend 17"
        steps.scrollToFriend(targetFriend)
                .openChatWithFriend(targetFriend);

        // 3. ვამოწმებ, რომ ჩატი გახსნილია ვისთანაც მინდოდა (ტექსტის შემოწმება ჰედერში)
        chatPage.chatHeaderTitle.check(ViewAssertions.matches(ViewMatchers.withText(targetFriend)));

        // 4. ვაგზავნი მისალმებას და ვამოწმებ, რომ ტექსტი ნამდვილად გაიგზავნა
        steps.sendMessage(greetingMessage);
        chatPage.getSentMessage(greetingMessage).check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}