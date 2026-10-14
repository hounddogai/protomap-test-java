package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CollateralEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CollateralEntry item = CollateralEntries.newCollateralEntry("code-221", "name-2");
        CollateralEntryView view = CollateralEntryViews.toCollateralEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CollateralEntryViews.toCollateralEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
