package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingTarget item = FilingTargets.newFilingTarget("code-372", "name-332");
        FilingTargetView view = FilingTargetViews.toFilingTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingTargetViews.toFilingTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
