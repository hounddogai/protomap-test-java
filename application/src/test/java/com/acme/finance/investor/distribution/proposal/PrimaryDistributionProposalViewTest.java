package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryDistributionProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("code-98", "title-973");
        PrimaryDistributionProposalView view = PrimaryDistributionProposalViews.toPrimaryDistributionProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryDistributionProposalViews.toPrimaryDistributionProposalViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
