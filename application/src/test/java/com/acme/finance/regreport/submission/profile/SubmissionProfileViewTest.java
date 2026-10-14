package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("code-359", "title-156");
        SubmissionProfileView view = SubmissionProfileViews.toSubmissionProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionProfileViews.toSubmissionProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
