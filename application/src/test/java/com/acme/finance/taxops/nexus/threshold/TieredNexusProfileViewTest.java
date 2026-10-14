package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredNexusProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredNexusProfile item = TieredNexusProfiles.newTieredNexusProfile("code-407", "label-921");
        TieredNexusProfileView view = TieredNexusProfileViews.toTieredNexusProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredNexusProfileViews.toTieredNexusProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
