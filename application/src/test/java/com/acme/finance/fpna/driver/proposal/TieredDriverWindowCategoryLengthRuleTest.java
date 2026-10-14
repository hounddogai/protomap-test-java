package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDriverWindowCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        TieredDriverWindowCategoryLengthRule rule = new TieredDriverWindowCategoryLengthRule(80);
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("x", "y");
        item.setCategory("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
