package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("code-60", "label-826");
        AmortizationClaimView view = AmortizationClaimViews.toAmortizationClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationClaimViews.toAmortizationClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
