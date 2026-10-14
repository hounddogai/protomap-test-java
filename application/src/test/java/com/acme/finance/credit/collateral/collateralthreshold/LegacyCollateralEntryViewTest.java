package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyCollateralEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyCollateralEntry item = LegacyCollateralEntries.newLegacyCollateralEntry("code-155", "label-519");
        LegacyCollateralEntryView view = LegacyCollateralEntryViews.toLegacyCollateralEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyCollateralEntryViews.toLegacyCollateralEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
