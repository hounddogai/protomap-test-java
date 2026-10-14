package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("code-748", "title-943");
        CommitmentProposalView view = CommitmentProposalViews.toCommitmentProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentProposalViews.toCommitmentProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
