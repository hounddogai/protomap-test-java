package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnDigestSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        TaxReturnDigestSegmentLengthRule rule = new TaxReturnDigestSegmentLengthRule(255);
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
