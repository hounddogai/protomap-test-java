package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("code-554", "label-52");
        SubmissionThresholdView view = SubmissionThresholdViews.toSubmissionThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionThresholdViews.toSubmissionThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
