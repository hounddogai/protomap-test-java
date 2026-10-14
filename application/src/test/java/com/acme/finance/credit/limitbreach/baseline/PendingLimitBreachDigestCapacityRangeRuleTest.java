package com.acme.finance.credit.limitbreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLimitBreachDigestCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        PendingLimitBreachDigestCapacityRangeRule rule = new PendingLimitBreachDigestCapacityRangeRule(1000, 3600);
        PendingLimitBreachDigest item = PendingLimitBreachDigests.newPendingLimitBreachDigest("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
