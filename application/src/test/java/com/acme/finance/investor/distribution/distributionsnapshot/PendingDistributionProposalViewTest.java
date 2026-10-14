package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingDistributionProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("code-691", "title-821");
        PendingDistributionProposalView view = PendingDistributionProposalViews.toPendingDistributionProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingDistributionProposalViews.toPendingDistributionProposalViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
