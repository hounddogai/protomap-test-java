package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverQuotaDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        DriverQuotaDurationMinutesRangeRule rule = new DriverQuotaDurationMinutesRangeRule(120, 120);
        DriverQuota item = DriverQuotas.newDriverQuota("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
