package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledAccrualDigestQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ScheduledAccrualDigestQuantityRangeRule rule = new ScheduledAccrualDigestQuantityRangeRule(1000, 1000);
        ScheduledAccrualDigest item = ScheduledAccrualDigests.newScheduledAccrualDigest("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
