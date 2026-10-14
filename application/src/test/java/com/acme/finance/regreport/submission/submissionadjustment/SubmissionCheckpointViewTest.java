package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionCheckpoint item = SubmissionCheckpoints.newSubmissionCheckpoint("code-249", "title-764");
        SubmissionCheckpointView view = SubmissionCheckpointViews.toSubmissionCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionCheckpointViews.toSubmissionCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
