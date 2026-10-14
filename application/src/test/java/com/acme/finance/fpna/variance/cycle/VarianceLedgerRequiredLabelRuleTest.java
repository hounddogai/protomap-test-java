package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceLedgerRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VarianceLedgerRequiredLabelRule rule = new VarianceLedgerRequiredLabelRule("variance ledger needs a value");
        VarianceLedger item = VarianceLedgers.newVarianceLedger("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
