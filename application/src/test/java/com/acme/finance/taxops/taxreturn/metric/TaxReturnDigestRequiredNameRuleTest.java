package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TaxReturnDigestRequiredNameRule rule = new TaxReturnDigestRequiredNameRule("tax return digest needs a value");
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
