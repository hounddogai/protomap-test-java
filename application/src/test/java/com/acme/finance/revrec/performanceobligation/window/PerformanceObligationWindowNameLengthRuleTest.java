package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PerformanceObligationWindowNameLengthRule rule = new PerformanceObligationWindowNameLengthRule(120);
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
