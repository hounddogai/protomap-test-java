package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverQuotaStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        DriverQuotaStartsAtRangeRule rule = new DriverQuotaStartsAtRangeRule(64, 120);
        DriverQuota item = DriverQuotas.newDriverQuota("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
