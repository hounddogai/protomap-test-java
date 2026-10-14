package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualRuleRequiredCodeRule rule = new AccrualRuleRequiredCodeRule("accrual rule needs an entry");
        AccrualRule item = AccrualRules.newAccrualRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
