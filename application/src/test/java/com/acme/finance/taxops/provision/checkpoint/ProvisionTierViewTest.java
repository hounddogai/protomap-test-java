package com.acme.finance.taxops.provision.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionTier item = ProvisionTiers.newProvisionTier("code-755", "title-976");
        ProvisionTierView view = ProvisionTierViews.toProvisionTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionTierViews.toProvisionTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
