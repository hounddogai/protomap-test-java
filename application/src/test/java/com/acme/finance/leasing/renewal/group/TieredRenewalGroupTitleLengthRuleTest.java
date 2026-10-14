package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRenewalGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredRenewalGroupTitleLengthRule rule = new TieredRenewalGroupTitleLengthRule(16);
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
