package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseBaselineNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RightOfUseBaselineNameLengthRule rule = new RightOfUseBaselineNameLengthRule(120);
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
