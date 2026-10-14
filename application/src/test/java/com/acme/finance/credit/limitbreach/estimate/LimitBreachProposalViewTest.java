package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachProposal item = LimitBreachProposals.newLimitBreachProposal("code-995", "name-652");
        LimitBreachProposalView view = LimitBreachProposalViews.toLimitBreachProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachProposalViews.toLimitBreachProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
