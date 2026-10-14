package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCovenantBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingCovenantBaselineRequiredCodeRule rule = new RollingCovenantBaselineRequiredCodeRule("rolling covenant baseline needs this field");
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
