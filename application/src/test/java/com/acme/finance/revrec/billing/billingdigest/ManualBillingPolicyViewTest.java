package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualBillingPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("code-728", "title-37");
        ManualBillingPolicyView view = ManualBillingPolicyViews.toManualBillingPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualBillingPolicyViews.toManualBillingPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
