package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingAttestationMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("code-682", "name-511");
        PendingAttestationMilestoneView view = PendingAttestationMilestoneViews.toPendingAttestationMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingAttestationMilestoneViews.toPendingAttestationMilestoneViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
