package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CovenantLedgerRequiredNameRule rule = new CovenantLedgerRequiredNameRule("covenant ledger needs an entry");
        CovenantLedger item = CovenantLedgers.newCovenantLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
