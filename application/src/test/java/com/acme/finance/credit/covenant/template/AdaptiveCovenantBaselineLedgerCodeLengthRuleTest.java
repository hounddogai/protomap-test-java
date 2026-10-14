package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCovenantBaselineLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        AdaptiveCovenantBaselineLedgerCodeLengthRule rule = new AdaptiveCovenantBaselineLedgerCodeLengthRule(255);
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("x", "y");
        item.setLedgerCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
