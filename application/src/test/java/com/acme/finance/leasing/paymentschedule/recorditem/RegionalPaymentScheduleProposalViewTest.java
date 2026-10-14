package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalPaymentScheduleProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalPaymentScheduleProposal item = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal("code-347", "name-18");
        RegionalPaymentScheduleProposalView view = RegionalPaymentScheduleProposalViews.toRegionalPaymentScheduleProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalPaymentScheduleProposalViews.toRegionalPaymentScheduleProposalViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
