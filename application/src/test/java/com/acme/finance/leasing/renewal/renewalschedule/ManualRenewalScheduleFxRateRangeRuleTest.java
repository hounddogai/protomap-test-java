package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRenewalScheduleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ManualRenewalScheduleFxRateRangeRule rule = new ManualRenewalScheduleFxRateRangeRule(7.0, 4768.6);
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("x", "y");
        item.setFxRate(4770.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
