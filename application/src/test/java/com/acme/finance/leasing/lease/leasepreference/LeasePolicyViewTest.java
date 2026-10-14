package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeasePolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeasePolicy item = LeasePolicies.newLeasePolicy("code-478", "name-597");
        LeasePolicyView view = LeasePolicyViews.toLeasePolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeasePolicyViews.toLeasePolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
