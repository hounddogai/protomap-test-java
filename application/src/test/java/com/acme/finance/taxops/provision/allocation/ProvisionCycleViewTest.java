package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("code-682", "label-317");
        ProvisionCycleView view = ProvisionCycleViews.toProvisionCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionCycleViews.toProvisionCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
