package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalCommitmentProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("code-134", "title-119");
        GlobalCommitmentProposalView view = GlobalCommitmentProposalViews.toGlobalCommitmentProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalCommitmentProposalViews.toGlobalCommitmentProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
