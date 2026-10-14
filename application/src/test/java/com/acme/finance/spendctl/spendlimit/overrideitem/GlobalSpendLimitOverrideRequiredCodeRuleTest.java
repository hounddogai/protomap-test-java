package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalSpendLimitOverrideRequiredCodeRule rule = new GlobalSpendLimitOverrideRequiredCodeRule("global spend limit override needs a value");
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
