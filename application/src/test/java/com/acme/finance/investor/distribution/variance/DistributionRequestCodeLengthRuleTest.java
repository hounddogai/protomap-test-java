package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionRequestCodeLengthRule rule = new DistributionRequestCodeLengthRule(32);
        DistributionRequest item = DistributionRequests.newDistributionRequest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
