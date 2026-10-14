package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictAttestationBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictAttestationBaseline item = StrictAttestationBaselines.newStrictAttestationBaseline("code-95", "label-22");
        StrictAttestationBaselineView view = StrictAttestationBaselineViews.toStrictAttestationBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictAttestationBaselineViews.toStrictAttestationBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
