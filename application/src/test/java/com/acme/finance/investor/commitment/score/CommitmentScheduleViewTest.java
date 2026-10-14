package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("code-835", "label-463");
        CommitmentScheduleView view = CommitmentScheduleViews.toCommitmentScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentScheduleViews.toCommitmentScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
