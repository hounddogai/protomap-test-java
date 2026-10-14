package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverQuotaCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        DriverQuotaCapacityRangeRule rule = new DriverQuotaCapacityRangeRule(16, 80);
        DriverQuota item = DriverQuotas.newDriverQuota("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
