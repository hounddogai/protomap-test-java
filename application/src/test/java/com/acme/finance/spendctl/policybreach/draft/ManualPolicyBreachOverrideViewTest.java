package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualPolicyBreachOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("code-309", "label-123");
        ManualPolicyBreachOverrideView view = ManualPolicyBreachOverrideViews.toManualPolicyBreachOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualPolicyBreachOverrideViews.toManualPolicyBreachOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
