package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedEliminationClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedEliminationClaim item = CappedEliminationClaims.newCappedEliminationClaim("code-59", "title-993");
        CappedEliminationClaimView view = CappedEliminationClaimViews.toCappedEliminationClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedEliminationClaimViews.toCappedEliminationClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
