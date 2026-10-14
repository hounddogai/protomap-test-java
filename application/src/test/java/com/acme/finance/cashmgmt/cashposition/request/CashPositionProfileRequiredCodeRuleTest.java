package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionProfileRequiredCodeRule rule = new CashPositionProfileRequiredCodeRule("cash position profile needs this field");
        CashPositionProfile item = CashPositionProfiles.newCashPositionProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
