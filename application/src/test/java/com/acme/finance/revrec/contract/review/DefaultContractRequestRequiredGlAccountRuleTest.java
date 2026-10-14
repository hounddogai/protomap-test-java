package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultContractRequestRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        DefaultContractRequestRequiredGlAccountRule rule = new DefaultContractRequestRequiredGlAccountRule("default contract request needs this field");
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
