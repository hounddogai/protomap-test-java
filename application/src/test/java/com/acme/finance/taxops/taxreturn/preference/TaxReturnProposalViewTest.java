package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("code-94", "name-421");
        TaxReturnProposalView view = TaxReturnProposalViews.toTaxReturnProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnProposalViews.toTaxReturnProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
