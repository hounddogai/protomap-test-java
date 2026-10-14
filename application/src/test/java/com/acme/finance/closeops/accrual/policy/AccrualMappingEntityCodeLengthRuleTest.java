package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualMappingEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        AccrualMappingEntityCodeLengthRule rule = new AccrualMappingEntityCodeLengthRule(3600);
        AccrualMapping item = AccrualMappings.newAccrualMapping("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
