package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPlanVersionLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictPlanVersionLedgerCodeLengthRule rule = new StrictPlanVersionLedgerCodeLengthRule(16);
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
