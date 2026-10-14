package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDriverBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredDriverBaselineCodeLengthRule rule = new TieredDriverBaselineCodeLengthRule(80);
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
