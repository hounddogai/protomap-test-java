package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotDigestMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        TaxLotDigestMinimumRangeRule rule = new TaxLotDigestMinimumRangeRule(4.1, 3394.0);
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("x", "y");
        item.setMinimum(3395.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
