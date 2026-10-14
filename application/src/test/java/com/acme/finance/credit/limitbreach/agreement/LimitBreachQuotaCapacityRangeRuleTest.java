package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachQuotaCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LimitBreachQuotaCapacityRangeRule rule = new LimitBreachQuotaCapacityRangeRule(16, 255);
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
