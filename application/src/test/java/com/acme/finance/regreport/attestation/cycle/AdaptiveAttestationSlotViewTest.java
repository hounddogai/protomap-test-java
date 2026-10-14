package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("code-126", "title-399");
        AdaptiveAttestationSlotView view = AdaptiveAttestationSlotViews.toAdaptiveAttestationSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveAttestationSlotViews.toAdaptiveAttestationSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
