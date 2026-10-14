package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("code-466", "name-401");
        StandalonePriceProposalView view = StandalonePriceProposalViews.toStandalonePriceProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceProposalViews.toStandalonePriceProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
