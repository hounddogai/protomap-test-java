package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRollupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CashPositionRollupRequiredNameRule rule = new CashPositionRollupRequiredNameRule("cash position rollup needs an entry");
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
