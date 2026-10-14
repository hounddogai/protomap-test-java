package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-864", "label-850");
        AllocationPreferenceView view = AllocationPreferenceViews.toAllocationPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationPreferenceViews.toAllocationPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
