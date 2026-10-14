package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingProposal item = RatingProposals.newRatingProposal("code-9", "name-216");
        RatingProposalView view = RatingProposalViews.toRatingProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingProposalViews.toRatingProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
