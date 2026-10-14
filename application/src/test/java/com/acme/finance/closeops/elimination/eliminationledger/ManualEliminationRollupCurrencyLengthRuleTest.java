package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualEliminationRollupCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ManualEliminationRollupCurrencyLengthRule rule = new ManualEliminationRollupCurrencyLengthRule(120);
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
