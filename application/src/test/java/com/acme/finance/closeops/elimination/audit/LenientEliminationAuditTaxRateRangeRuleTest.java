package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientEliminationAuditTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        LenientEliminationAuditTaxRateRangeRule rule = new LenientEliminationAuditTaxRateRangeRule(0.4, 2988.3);
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("x", "y");
        item.setTaxRate(2989.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
