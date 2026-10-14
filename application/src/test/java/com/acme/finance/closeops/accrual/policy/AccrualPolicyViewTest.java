package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualPolicy item = AccrualPolicies.newAccrualPolicy("code-155", "title-33");
        AccrualPolicyView view = AccrualPolicyViews.toAccrualPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualPolicyViews.toAccrualPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
