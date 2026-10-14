package com.acme.finance.taxops.provision.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionPolicy item = ProvisionPolicies.newProvisionPolicy("code-134", "title-531");
        ProvisionPolicyView view = ProvisionPolicyViews.toProvisionPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionPolicyViews.toProvisionPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
