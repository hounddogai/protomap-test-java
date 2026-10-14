package com.acme.finance.regreport.attestation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyAttestationPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("code-823", "label-221");
        LegacyAttestationPreferenceView view = LegacyAttestationPreferenceViews.toLegacyAttestationPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyAttestationPreferenceViews.toLegacyAttestationPreferenceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
