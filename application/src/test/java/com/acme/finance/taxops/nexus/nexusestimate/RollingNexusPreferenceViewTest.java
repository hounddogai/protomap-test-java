package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingNexusPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("code-174", "label-683");
        RollingNexusPreferenceView view = RollingNexusPreferenceViews.toRollingNexusPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingNexusPreferenceViews.toRollingNexusPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
