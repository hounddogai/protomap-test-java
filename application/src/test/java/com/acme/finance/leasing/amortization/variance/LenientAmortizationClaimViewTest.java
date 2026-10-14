package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientAmortizationClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("code-986", "label-632");
        LenientAmortizationClaimView view = LenientAmortizationClaimViews.toLenientAmortizationClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientAmortizationClaimViews.toLenientAmortizationClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
