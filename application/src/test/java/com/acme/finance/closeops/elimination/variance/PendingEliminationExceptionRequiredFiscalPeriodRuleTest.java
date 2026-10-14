package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingEliminationExceptionRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        PendingEliminationExceptionRequiredFiscalPeriodRule rule = new PendingEliminationExceptionRequiredFiscalPeriodRule(
                "pending elimination exception needs this field");
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
