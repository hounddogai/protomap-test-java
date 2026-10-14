package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementProfileRequiredCodeRule rule = new RemeasurementProfileRequiredCodeRule("remeasurement profile needs a value");
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
