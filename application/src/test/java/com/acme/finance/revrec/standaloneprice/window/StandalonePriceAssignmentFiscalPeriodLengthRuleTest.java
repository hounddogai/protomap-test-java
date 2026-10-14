package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceAssignmentFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        StandalonePriceAssignmentFiscalPeriodLengthRule rule = new StandalonePriceAssignmentFiscalPeriodLengthRule(255);
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
