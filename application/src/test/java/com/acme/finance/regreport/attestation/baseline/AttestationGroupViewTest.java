package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationGroup item = AttestationGroups.newAttestationGroup("code-480", "name-50");
        AttestationGroupView view = AttestationGroupViews.toAttestationGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationGroupViews.toAttestationGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
