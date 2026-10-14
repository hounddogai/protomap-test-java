package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionTargetRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        CashPositionTargetRequiredEntityCodeRule rule = new CashPositionTargetRequiredEntityCodeRule("cash position target needs an entry");
        CashPositionTarget item = CashPositionTargets.newCashPositionTarget("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
