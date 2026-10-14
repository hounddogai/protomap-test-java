package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverTargetRequiredCodeRule rule = new DriverTargetRequiredCodeRule("driver target needs an entry");
        DriverTarget item = DriverTargets.newDriverTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
