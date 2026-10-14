package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitOverrideRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        SpendLimitOverrideRequiredChecksumRule rule = new SpendLimitOverrideRequiredChecksumRule("spend limit override needs this field");
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
