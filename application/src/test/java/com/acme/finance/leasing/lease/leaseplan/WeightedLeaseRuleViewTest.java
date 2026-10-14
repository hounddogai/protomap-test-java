package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedLeaseRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("code-291", "label-41");
        WeightedLeaseRuleView view = WeightedLeaseRuleViews.toWeightedLeaseRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedLeaseRuleViews.toWeightedLeaseRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
