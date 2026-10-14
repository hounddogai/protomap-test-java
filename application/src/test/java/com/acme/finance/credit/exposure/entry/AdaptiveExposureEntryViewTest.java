package com.acme.finance.credit.exposure.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveExposureEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("code-783", "title-826");
        AdaptiveExposureEntryView view = AdaptiveExposureEntryViews.toAdaptiveExposureEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveExposureEntryViews.toAdaptiveExposureEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
