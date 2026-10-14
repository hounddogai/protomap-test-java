package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDriverWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredDriverWindowRequiredCodeRule rule = new TieredDriverWindowRequiredCodeRule("tiered driver window needs this field");
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
