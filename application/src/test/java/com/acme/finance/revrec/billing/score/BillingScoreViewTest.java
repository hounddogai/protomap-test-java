package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingScore item = BillingScores.newBillingScore("code-91", "label-818");
        BillingScoreView view = BillingScoreViews.toBillingScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingScoreViews.toBillingScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
