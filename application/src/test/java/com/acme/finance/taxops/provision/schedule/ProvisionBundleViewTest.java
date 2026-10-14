package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionBundle item = ProvisionBundles.newProvisionBundle("code-455", "label-998");
        ProvisionBundleView view = ProvisionBundleViews.toProvisionBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionBundleViews.toProvisionBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
