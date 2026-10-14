package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingProposal item = BillingProposals.newBillingProposal("code-631", "title-513");
        BillingProposalView view = BillingProposalViews.toBillingProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingProposalViews.toBillingProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
