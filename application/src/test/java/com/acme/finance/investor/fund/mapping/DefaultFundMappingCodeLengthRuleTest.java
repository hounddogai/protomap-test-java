package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultFundMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultFundMappingCodeLengthRule rule = new DefaultFundMappingCodeLengthRule(80);
        DefaultFundMapping item = DefaultFundMappings.newDefaultFundMapping("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
