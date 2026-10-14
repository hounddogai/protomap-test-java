package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseBaselineRequiredCodeRule rule = new RightOfUseBaselineRequiredCodeRule("right of use baseline needs this field");
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
