package com.acme.finance.revrec.billing.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultBillingSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultBillingSnapshotRequiredTitleRule rule = new DefaultBillingSnapshotRequiredTitleRule("default billing snapshot needs an entry");
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
