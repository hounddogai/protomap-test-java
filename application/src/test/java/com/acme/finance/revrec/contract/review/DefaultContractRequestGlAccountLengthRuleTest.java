package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultContractRequestGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        DefaultContractRequestGlAccountLengthRule rule = new DefaultContractRequestGlAccountLengthRule(64);
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("x", "y");
        item.setGlAccount("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
