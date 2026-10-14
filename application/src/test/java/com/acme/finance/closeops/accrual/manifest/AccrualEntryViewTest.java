package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualEntry item = AccrualEntries.newAccrualEntry("code-394", "title-184");
        AccrualEntryView view = AccrualEntryViews.toAccrualEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualEntryViews.toAccrualEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
