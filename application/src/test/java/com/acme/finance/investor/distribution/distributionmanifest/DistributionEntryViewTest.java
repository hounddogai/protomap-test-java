package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionEntry item = DistributionEntries.newDistributionEntry("code-200", "title-964");
        DistributionEntryView view = DistributionEntryViews.toDistributionEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionEntryViews.toDistributionEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
