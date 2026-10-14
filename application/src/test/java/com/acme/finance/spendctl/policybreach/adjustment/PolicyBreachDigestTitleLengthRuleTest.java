package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachDigestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PolicyBreachDigestTitleLengthRule rule = new PolicyBreachDigestTitleLengthRule(64);
        PolicyBreachDigest item = PolicyBreachDigests.newPolicyBreachDigest("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
