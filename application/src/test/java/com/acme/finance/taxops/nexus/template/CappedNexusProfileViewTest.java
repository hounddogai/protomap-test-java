package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedNexusProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedNexusProfile item = CappedNexusProfiles.newCappedNexusProfile("code-455", "name-838");
        CappedNexusProfileView view = CappedNexusProfileViews.toCappedNexusProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedNexusProfileViews.toCappedNexusProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
