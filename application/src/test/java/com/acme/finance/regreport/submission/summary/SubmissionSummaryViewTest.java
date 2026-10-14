package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("code-151", "label-558");
        SubmissionSummaryView view = SubmissionSummaryViews.toSubmissionSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionSummaryViews.toSubmissionSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
