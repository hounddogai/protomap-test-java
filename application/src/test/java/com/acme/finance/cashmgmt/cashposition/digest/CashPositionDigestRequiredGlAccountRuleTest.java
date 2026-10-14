package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionDigestRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        CashPositionDigestRequiredGlAccountRule rule = new CashPositionDigestRequiredGlAccountRule("cash position digest needs a value");
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
