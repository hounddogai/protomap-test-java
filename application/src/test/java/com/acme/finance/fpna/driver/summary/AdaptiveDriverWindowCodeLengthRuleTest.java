package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDriverWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveDriverWindowCodeLengthRule rule = new AdaptiveDriverWindowCodeLengthRule(64);
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
