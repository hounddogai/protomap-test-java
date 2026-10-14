package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSummaryLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        DeferralSummaryLedgerCodeLengthRule rule = new DeferralSummaryLedgerCodeLengthRule(64);
        DeferralSummary item = DeferralSummaries.newDeferralSummary("x", "y");
        item.setLedgerCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
