package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-810", "name-154");
        AllocationProposalView view = AllocationProposalViews.toAllocationProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationProposalViews.toAllocationProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
