package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultDeferralSegmentRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        DefaultDeferralSegmentRequiredLedgerCodeRule rule = new DefaultDeferralSegmentRequiredLedgerCodeRule("default deferral segment needs a value");
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
