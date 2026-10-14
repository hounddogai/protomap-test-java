package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalPolicy item = RenewalPolicies.newRenewalPolicy("code-11", "name-537");
        RenewalPolicyView view = RenewalPolicyViews.toRenewalPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalPolicyViews.toRenewalPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
