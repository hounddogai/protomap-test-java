package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantLedgerValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        CovenantLedgerValueDateRangeRule rule = new CovenantLedgerValueDateRangeRule(64, 80);
        CovenantLedger item = CovenantLedgers.newCovenantLedger("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
