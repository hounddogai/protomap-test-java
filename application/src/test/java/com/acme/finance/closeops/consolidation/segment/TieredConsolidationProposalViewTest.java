package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredConsolidationProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("code-853", "name-608");
        TieredConsolidationProposalView view = TieredConsolidationProposalViews.toTieredConsolidationProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredConsolidationProposalViews.toTieredConsolidationProposalViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
