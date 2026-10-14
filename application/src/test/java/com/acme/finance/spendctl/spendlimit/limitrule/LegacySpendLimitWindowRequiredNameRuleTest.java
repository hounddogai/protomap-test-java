package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacySpendLimitWindowRequiredNameRule rule = new LegacySpendLimitWindowRequiredNameRule("legacy spend limit window needs a value");
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
