package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("code-861", "name-743");
        ScheduledPaymentScheduleScoreView view = ScheduledPaymentScheduleScoreViews.toScheduledPaymentScheduleScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledPaymentScheduleScoreViews.toScheduledPaymentScheduleScoreViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
