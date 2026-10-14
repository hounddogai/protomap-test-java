package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultContractRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultContractRequestCodeLengthRule rule = new DefaultContractRequestCodeLengthRule(16);
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
