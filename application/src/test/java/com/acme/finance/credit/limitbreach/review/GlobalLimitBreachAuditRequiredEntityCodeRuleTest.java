package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalLimitBreachAuditRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        GlobalLimitBreachAuditRequiredEntityCodeRule rule = new GlobalLimitBreachAuditRequiredEntityCodeRule("global limit breach audit needs a value");
        GlobalLimitBreachAudit item = GlobalLimitBreachAudits.newGlobalLimitBreachAudit("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
