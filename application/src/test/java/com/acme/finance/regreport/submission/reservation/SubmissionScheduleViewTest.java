package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("code-431", "label-59");
        SubmissionScheduleView view = SubmissionScheduleViews.toSubmissionScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionScheduleViews.toSubmissionScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
