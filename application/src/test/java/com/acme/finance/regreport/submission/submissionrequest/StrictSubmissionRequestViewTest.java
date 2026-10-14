package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictSubmissionRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictSubmissionRequest item = StrictSubmissionRequests.newStrictSubmissionRequest("code-219", "name-921");
        StrictSubmissionRequestView view = StrictSubmissionRequestViews.toStrictSubmissionRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictSubmissionRequestViews.toStrictSubmissionRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
