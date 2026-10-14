package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionTemplatePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        CashPositionTemplatePriorityRangeRule rule = new CashPositionTemplatePriorityRangeRule(255, 86400);
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
