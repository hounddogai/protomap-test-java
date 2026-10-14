package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotVarianceRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        DefaultTaxLotVarianceRequiredGlAccountRule rule = new DefaultTaxLotVarianceRequiredGlAccountRule("default tax lot variance needs an entry");
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
