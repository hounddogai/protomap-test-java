package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantLedgerMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        CovenantLedgerMinimumRangeRule rule = new CovenantLedgerMinimumRangeRule(6.4, 722.3);
        CovenantLedger item = CovenantLedgers.newCovenantLedger("x", "y");
        item.setMinimum(723.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
