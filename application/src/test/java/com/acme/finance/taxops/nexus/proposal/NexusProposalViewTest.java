package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusProposal item = NexusProposals.newNexusProposal("code-846", "title-26");
        NexusProposalView view = NexusProposalViews.toNexusProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusProposalViews.toNexusProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
