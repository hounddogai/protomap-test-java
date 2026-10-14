package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryCommitmentScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("code-152", "label-978");
        PrimaryCommitmentScheduleView view = PrimaryCommitmentScheduleViews.toPrimaryCommitmentScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryCommitmentScheduleViews.toPrimaryCommitmentScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
