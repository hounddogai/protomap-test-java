package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationCheckpointInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        CappedEliminationCheckpointInvoiceRefLengthRule rule = new CappedEliminationCheckpointInvoiceRefLengthRule(1000);
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("x", "y");
        item.setInvoiceRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
