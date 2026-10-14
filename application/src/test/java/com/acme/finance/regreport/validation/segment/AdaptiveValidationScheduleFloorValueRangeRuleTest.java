package com.acme.finance.regreport.validation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveValidationScheduleFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        AdaptiveValidationScheduleFloorValueRangeRule rule = new AdaptiveValidationScheduleFloorValueRangeRule(7.3, 725.6);
        AdaptiveValidationSchedule item = AdaptiveValidationSchedules.newAdaptiveValidationSchedule("x", "y");
        item.setFloorValue(727.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
