package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledAttestationBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("code-981", "label-437");
        ScheduledAttestationBaselineView view = ScheduledAttestationBaselineViews.toScheduledAttestationBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledAttestationBaselineViews.toScheduledAttestationBaselineViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
