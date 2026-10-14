package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("code-234", "label-738");
        AdaptiveNexusBundleView view = AdaptiveNexusBundleViews.toAdaptiveNexusBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveNexusBundleViews.toAdaptiveNexusBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
