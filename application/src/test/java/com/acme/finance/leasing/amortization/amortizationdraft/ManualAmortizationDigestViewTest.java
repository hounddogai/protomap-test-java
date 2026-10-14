package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualAmortizationDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualAmortizationDigest item = ManualAmortizationDigests.newManualAmortizationDigest("code-30", "title-188");
        ManualAmortizationDigestView view = ManualAmortizationDigestViews.toManualAmortizationDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualAmortizationDigestViews.toManualAmortizationDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
