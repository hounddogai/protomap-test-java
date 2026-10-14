package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDriverWindowRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        AdaptiveDriverWindowRequiredEntityCodeRule rule = new AdaptiveDriverWindowRequiredEntityCodeRule("adaptive driver window needs a value");
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
