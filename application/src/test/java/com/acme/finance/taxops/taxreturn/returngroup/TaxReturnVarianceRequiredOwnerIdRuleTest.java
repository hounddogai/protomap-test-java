package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnVarianceRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        TaxReturnVarianceRequiredOwnerIdRule rule = new TaxReturnVarianceRequiredOwnerIdRule("tax return variance needs a value");
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
