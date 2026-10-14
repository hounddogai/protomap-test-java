package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseScheduleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        GlobalLeaseScheduleFxRateRangeRule rule = new GlobalLeaseScheduleFxRateRangeRule(6.4, 4163.9);
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("x", "y");
        item.setFxRate(4165.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
