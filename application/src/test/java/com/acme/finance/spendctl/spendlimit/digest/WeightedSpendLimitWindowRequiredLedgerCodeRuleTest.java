package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitWindowRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        WeightedSpendLimitWindowRequiredLedgerCodeRule rule = new WeightedSpendLimitWindowRequiredLedgerCodeRule("weighted spend limit window needs an entry");
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
