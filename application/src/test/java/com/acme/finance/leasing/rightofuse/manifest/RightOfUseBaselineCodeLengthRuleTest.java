package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RightOfUseBaselineCodeLengthRule rule = new RightOfUseBaselineCodeLengthRule(80);
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
