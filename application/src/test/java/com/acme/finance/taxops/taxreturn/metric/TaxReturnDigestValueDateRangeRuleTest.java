package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnDigestValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        TaxReturnDigestValueDateRangeRule rule = new TaxReturnDigestValueDateRangeRule(32, 32);
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("x", "y");
        item.setValueDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
