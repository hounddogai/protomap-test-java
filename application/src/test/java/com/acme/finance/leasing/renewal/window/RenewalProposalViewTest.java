package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalProposal item = RenewalProposals.newRenewalProposal("code-320", "label-716");
        RenewalProposalView view = RenewalProposalViews.toRenewalProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalProposalViews.toRenewalProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
