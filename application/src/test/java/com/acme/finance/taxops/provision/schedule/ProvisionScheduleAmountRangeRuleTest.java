package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionScheduleAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ProvisionScheduleAmountRangeRule rule = new ProvisionScheduleAmountRangeRule(8.7, 1573.2);
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("x", "y");
        item.setAmount(1574.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
