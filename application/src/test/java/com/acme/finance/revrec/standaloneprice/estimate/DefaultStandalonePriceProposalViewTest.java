package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultStandalonePriceProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("code-761", "label-16");
        DefaultStandalonePriceProposalView view = DefaultStandalonePriceProposalViews.toDefaultStandalonePriceProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultStandalonePriceProposalViews.toDefaultStandalonePriceProposalViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
