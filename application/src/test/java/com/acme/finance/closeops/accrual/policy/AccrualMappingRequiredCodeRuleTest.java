package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualMappingRequiredCodeRule rule = new AccrualMappingRequiredCodeRule("accrual mapping needs an entry");
        AccrualMapping item = AccrualMappings.newAccrualMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
