package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualPeriodCloseClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("code-180", "label-524");
        ManualPeriodCloseClaimView view = ManualPeriodCloseClaimViews.toManualPeriodCloseClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualPeriodCloseClaimViews.toManualPeriodCloseClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
