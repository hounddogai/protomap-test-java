package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundProposal item = FundProposals.newFundProposal("code-892", "name-770");
        FundProposalView view = FundProposalViews.toFundProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundProposalViews.toFundProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
