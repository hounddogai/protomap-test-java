package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionDigestCodeLengthRule rule = new CashPositionDigestCodeLengthRule(1000);
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
