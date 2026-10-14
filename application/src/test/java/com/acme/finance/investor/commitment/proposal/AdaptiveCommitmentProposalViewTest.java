package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveCommitmentProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("code-884", "label-289");
        AdaptiveCommitmentProposalView view = AdaptiveCommitmentProposalViews.toAdaptiveCommitmentProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveCommitmentProposalViews.toAdaptiveCommitmentProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
