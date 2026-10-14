package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDriverWindowEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        AdaptiveDriverWindowEntityCodeLengthRule rule = new AdaptiveDriverWindowEntityCodeLengthRule(32);
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("x", "y");
        item.setEntityCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
