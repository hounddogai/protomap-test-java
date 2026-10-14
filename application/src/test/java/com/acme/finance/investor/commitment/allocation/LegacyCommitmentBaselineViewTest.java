package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyCommitmentBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyCommitmentBaseline item = LegacyCommitmentBaselines.newLegacyCommitmentBaseline("code-971", "name-969");
        LegacyCommitmentBaselineView view = LegacyCommitmentBaselineViews.toLegacyCommitmentBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyCommitmentBaselineViews.toLegacyCommitmentBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
