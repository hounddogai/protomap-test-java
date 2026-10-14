package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualLimitBreachProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("code-193", "label-810");
        ManualLimitBreachProposalView view = ManualLimitBreachProposalViews.toManualLimitBreachProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualLimitBreachProposalViews.toManualLimitBreachProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
