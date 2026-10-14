package com.acme.finance.regreport.submission.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictSubmissionCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictSubmissionCheckpoint item = StrictSubmissionCheckpoints.newStrictSubmissionCheckpoint("code-166", "title-979");
        StrictSubmissionCheckpointView view = StrictSubmissionCheckpointViews.toStrictSubmissionCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictSubmissionCheckpointViews.toStrictSubmissionCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
