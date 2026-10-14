package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionPreference item = SubmissionPreferences.newSubmissionPreference("code-212", "name-151");
        SubmissionPreferenceView view = SubmissionPreferenceViews.toSubmissionPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionPreferenceViews.toSubmissionPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
