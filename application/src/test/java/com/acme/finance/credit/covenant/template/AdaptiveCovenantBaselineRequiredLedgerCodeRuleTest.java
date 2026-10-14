package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCovenantBaselineRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        AdaptiveCovenantBaselineRequiredLedgerCodeRule rule = new AdaptiveCovenantBaselineRequiredLedgerCodeRule("adaptive covenant baseline needs a value");
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
