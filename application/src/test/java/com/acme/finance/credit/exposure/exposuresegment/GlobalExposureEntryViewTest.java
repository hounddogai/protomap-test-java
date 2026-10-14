package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalExposureEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalExposureEntry item = GlobalExposureEntries.newGlobalExposureEntry("code-833", "name-310");
        GlobalExposureEntryView view = GlobalExposureEntryViews.toGlobalExposureEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalExposureEntryViews.toGlobalExposureEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
