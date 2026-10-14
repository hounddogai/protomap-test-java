package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPlanVersionDigestRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        PrimaryPlanVersionDigestRequiredGlAccountRule rule = new PrimaryPlanVersionDigestRequiredGlAccountRule("primary plan version digest needs this field");
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
