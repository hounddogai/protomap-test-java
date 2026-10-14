package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionDigestSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        CashPositionDigestSummaryLengthRule rule = new CashPositionDigestSummaryLengthRule(16);
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("x", "y");
        item.setSummary("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
