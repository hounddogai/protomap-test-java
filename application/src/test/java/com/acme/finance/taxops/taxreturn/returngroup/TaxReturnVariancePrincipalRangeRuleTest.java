package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnVariancePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        TaxReturnVariancePrincipalRangeRule rule = new TaxReturnVariancePrincipalRangeRule(4.0, 1208.6);
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("x", "y");
        item.setPrincipal(1210.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
