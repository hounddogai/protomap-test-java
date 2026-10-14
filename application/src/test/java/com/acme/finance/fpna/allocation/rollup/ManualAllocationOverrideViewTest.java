package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualAllocationOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualAllocationOverride item = ManualAllocationOverrides.newManualAllocationOverride("code-832", "name-78");
        ManualAllocationOverrideView view = ManualAllocationOverrideViews.toManualAllocationOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualAllocationOverrideViews.toManualAllocationOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
