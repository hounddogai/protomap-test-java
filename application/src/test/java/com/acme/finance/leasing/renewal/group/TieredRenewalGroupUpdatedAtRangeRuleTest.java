package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRenewalGroupUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        TieredRenewalGroupUpdatedAtRangeRule rule = new TieredRenewalGroupUpdatedAtRangeRule(16, 255);
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
