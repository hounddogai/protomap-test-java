package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("code-578", "title-633");
        SubmissionRequestView view = SubmissionRequestViews.toSubmissionRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionRequestViews.toSubmissionRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
