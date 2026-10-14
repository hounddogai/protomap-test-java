package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionTemplateRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CashPositionTemplateRequiredSummaryRule rule = new CashPositionTemplateRequiredSummaryRule("cash position template needs an entry");
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
