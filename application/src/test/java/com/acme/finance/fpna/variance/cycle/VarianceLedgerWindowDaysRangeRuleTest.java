package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceLedgerWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        VarianceLedgerWindowDaysRangeRule rule = new VarianceLedgerWindowDaysRangeRule(16, 86400);
        VarianceLedger item = VarianceLedgers.newVarianceLedger("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
