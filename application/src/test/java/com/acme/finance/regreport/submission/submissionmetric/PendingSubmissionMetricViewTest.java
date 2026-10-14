package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingSubmissionMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingSubmissionMetric item = PendingSubmissionMetrics.newPendingSubmissionMetric("code-988", "label-86");
        PendingSubmissionMetricView view = PendingSubmissionMetricViews.toPendingSubmissionMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingSubmissionMetricViews.toPendingSubmissionMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
