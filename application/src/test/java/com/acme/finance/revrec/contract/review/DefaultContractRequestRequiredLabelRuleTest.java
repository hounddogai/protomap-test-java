package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultContractRequestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DefaultContractRequestRequiredLabelRule rule = new DefaultContractRequestRequiredLabelRule("default contract request needs a value");
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
