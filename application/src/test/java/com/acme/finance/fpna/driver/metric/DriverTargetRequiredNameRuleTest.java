package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DriverTargetRequiredNameRule rule = new DriverTargetRequiredNameRule("driver target needs an entry");
        DriverTarget item = DriverTargets.newDriverTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
