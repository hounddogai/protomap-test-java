package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalAttestationTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("code-172", "name-738");
        GlobalAttestationTargetView view = GlobalAttestationTargetViews.toGlobalAttestationTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalAttestationTargetViews.toGlobalAttestationTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
