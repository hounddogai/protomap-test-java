package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalRenewalProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("code-478", "name-602");
        GlobalRenewalProposalView view = GlobalRenewalProposalViews.toGlobalRenewalProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalRenewalProposalViews.toGlobalRenewalProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
