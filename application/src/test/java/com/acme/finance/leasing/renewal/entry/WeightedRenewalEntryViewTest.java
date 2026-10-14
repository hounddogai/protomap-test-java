package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedRenewalEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("code-485", "title-23");
        WeightedRenewalEntryView view = WeightedRenewalEntryViews.toWeightedRenewalEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedRenewalEntryViews.toWeightedRenewalEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
