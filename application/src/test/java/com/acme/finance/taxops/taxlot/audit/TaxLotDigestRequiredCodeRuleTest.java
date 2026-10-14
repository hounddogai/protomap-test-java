package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotDigestRequiredCodeRule rule = new TaxLotDigestRequiredCodeRule("tax lot digest needs a value");
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
