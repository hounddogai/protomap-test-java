package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSummaryChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        DeferralSummaryChecksumLengthRule rule = new DeferralSummaryChecksumLengthRule(255);
        DeferralSummary item = DeferralSummaries.newDeferralSummary("x", "y");
        item.setChecksum("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
