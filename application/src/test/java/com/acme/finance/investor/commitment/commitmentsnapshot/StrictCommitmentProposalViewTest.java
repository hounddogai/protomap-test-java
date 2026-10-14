package com.acme.finance.investor.commitment.commitmentsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictCommitmentProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictCommitmentProposal item = StrictCommitmentProposals.newStrictCommitmentProposal("code-480", "label-932");
        StrictCommitmentProposalView view = StrictCommitmentProposalViews.toStrictCommitmentProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictCommitmentProposalViews.toStrictCommitmentProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
