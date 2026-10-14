package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        StrictLimitBreachEstimateRequiredOwnerIdRule rule = new StrictLimitBreachEstimateRequiredOwnerIdRule("strict limit breach estimate needs a value");
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
