package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictRenewalPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("code-168", "title-214");
        StrictRenewalPolicyView view = StrictRenewalPolicyViews.toStrictRenewalPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictRenewalPolicyViews.toStrictRenewalPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
