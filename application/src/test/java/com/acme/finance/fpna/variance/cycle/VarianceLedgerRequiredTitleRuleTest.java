package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        VarianceLedgerRequiredTitleRule rule = new VarianceLedgerRequiredTitleRule("variance ledger needs a value");
        VarianceLedger item = VarianceLedgers.newVarianceLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
