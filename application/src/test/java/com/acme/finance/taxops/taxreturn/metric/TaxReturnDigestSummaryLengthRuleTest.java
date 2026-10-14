package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnDigestSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        TaxReturnDigestSummaryLengthRule rule = new TaxReturnDigestSummaryLengthRule(64);
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("x", "y");
        item.setSummary("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
