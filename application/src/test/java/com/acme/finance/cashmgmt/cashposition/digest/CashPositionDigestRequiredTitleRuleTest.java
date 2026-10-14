package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CashPositionDigestRequiredTitleRule rule = new CashPositionDigestRequiredTitleRule("cash position digest needs an entry");
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
