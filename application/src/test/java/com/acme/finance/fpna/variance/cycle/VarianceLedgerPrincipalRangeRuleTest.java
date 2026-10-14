package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceLedgerPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        VarianceLedgerPrincipalRangeRule rule = new VarianceLedgerPrincipalRangeRule(9.6, 786.2);
        VarianceLedger item = VarianceLedgers.newVarianceLedger("x", "y");
        item.setPrincipal(787.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
