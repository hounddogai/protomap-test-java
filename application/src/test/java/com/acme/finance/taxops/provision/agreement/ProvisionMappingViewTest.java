package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("code-591", "name-247");
        ProvisionMappingView view = ProvisionMappingViews.toProvisionMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionMappingViews.toProvisionMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
