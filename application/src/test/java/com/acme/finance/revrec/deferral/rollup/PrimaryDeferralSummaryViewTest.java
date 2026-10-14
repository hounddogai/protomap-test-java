package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryDeferralSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("code-433", "label-252");
        PrimaryDeferralSummaryView view = PrimaryDeferralSummaryViews.toPrimaryDeferralSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryDeferralSummaryViews.toPrimaryDeferralSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
