package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRenewalScheduleMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ManualRenewalScheduleMarginRangeRule rule = new ManualRenewalScheduleMarginRangeRule(2.0, 2293.9);
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("x", "y");
        item.setMargin(2295.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
