package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VarianceLedgerRequiredCodeRule rule = new VarianceLedgerRequiredCodeRule("variance ledger needs this field");
        VarianceLedger item = VarianceLedgers.newVarianceLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
