package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionTier item = SubmissionTiers.newSubmissionTier("code-231", "title-583");
        SubmissionTierView view = SubmissionTierViews.toSubmissionTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionTierViews.toSubmissionTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
