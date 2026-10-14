package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveAttestationGroup item = AdaptiveAttestationGroups.newAdaptiveAttestationGroup("code-659", "name-801");
        AdaptiveAttestationGroupView view = AdaptiveAttestationGroupViews.toAdaptiveAttestationGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveAttestationGroupViews.toAdaptiveAttestationGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
