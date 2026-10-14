package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationPlan item = AttestationPlans.newAttestationPlan("code-702", "name-959");
        AttestationPlanView view = AttestationPlanViews.toAttestationPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationPlanViews.toAttestationPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
