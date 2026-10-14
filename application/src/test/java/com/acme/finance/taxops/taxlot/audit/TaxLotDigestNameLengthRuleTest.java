package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotDigestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxLotDigestNameLengthRule rule = new TaxLotDigestNameLengthRule(1000);
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
