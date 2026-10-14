package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverCycleRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        DriverCycleRequiredEntityCodeRule rule = new DriverCycleRequiredEntityCodeRule("driver cycle needs an entry");
        DriverCycle item = DriverCycles.newDriverCycle("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
