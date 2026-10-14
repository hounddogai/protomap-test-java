package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseRule item = LeaseRules.newLeaseRule("code-88", "name-622");
        LeaseRuleView view = LeaseRuleViews.toLeaseRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseRuleViews.toLeaseRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
