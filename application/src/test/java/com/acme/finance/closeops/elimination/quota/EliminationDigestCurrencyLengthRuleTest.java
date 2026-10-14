package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationDigestCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        EliminationDigestCurrencyLengthRule rule = new EliminationDigestCurrencyLengthRule(16);
        EliminationDigest item = EliminationDigests.newEliminationDigest("x", "y");
        item.setCurrency("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
