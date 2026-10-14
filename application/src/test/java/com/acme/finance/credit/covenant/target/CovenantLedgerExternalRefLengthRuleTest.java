package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantLedgerExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        CovenantLedgerExternalRefLengthRule rule = new CovenantLedgerExternalRefLengthRule(86400);
        CovenantLedger item = CovenantLedgers.newCovenantLedger("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
