package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverCycleRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        DriverCycleRequiredCategoryRule rule = new DriverCycleRequiredCategoryRule("driver cycle needs an entry");
        DriverCycle item = DriverCycles.newDriverCycle("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
