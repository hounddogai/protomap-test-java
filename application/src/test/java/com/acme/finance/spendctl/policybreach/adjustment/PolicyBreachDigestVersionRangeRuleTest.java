package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachDigestVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        PolicyBreachDigestVersionRangeRule rule = new PolicyBreachDigestVersionRangeRule(16, 80);
        PolicyBreachDigest item = PolicyBreachDigests.newPolicyBreachDigest("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
