package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("code-771", "title-457");
        CommitmentClaimView view = CommitmentClaimViews.toCommitmentClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentClaimViews.toCommitmentClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
