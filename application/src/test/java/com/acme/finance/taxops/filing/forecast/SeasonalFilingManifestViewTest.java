package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalFilingManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalFilingManifest item = SeasonalFilingManifests.newSeasonalFilingManifest("code-437", "title-697");
        SeasonalFilingManifestView view = SeasonalFilingManifestViews.toSeasonalFilingManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalFilingManifestViews.toSeasonalFilingManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
