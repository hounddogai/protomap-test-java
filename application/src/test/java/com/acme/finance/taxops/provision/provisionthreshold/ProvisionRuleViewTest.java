package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionRule item = ProvisionRules.newProvisionRule("code-569", "label-408");
        ProvisionRuleView view = ProvisionRuleViews.toProvisionRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionRuleViews.toProvisionRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
