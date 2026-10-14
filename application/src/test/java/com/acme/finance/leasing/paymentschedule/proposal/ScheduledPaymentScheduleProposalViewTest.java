package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("code-409", "name-476");
        ScheduledPaymentScheduleProposalView view = ScheduledPaymentScheduleProposalViews.toScheduledPaymentScheduleProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledPaymentScheduleProposalViews.toScheduledPaymentScheduleProposalViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
