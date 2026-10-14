package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnProposal item = StatutoryReturnProposals.newStatutoryReturnProposal("code-880", "title-762");
        StatutoryReturnProposalView view = StatutoryReturnProposalViews.toStatutoryReturnProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnProposalViews.toStatutoryReturnProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
