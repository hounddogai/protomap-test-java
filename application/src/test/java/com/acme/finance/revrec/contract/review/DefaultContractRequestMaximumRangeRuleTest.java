package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultContractRequestMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        DefaultContractRequestMaximumRangeRule rule = new DefaultContractRequestMaximumRangeRule(7.4, 2556.9);
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("x", "y");
        item.setMaximum(2558.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
