package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitWindowLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        WeightedSpendLimitWindowLedgerCodeLengthRule rule = new WeightedSpendLimitWindowLedgerCodeLengthRule(80);
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("x", "y");
        item.setLedgerCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
