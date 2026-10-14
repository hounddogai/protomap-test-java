package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryFundProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryFundProposal item = PrimaryFundProposals.newPrimaryFundProposal("code-291", "title-499");
        PrimaryFundProposalView view = PrimaryFundProposalViews.toPrimaryFundProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryFundProposalViews.toPrimaryFundProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
