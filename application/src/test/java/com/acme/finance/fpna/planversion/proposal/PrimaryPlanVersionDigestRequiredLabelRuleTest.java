package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPlanVersionDigestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimaryPlanVersionDigestRequiredLabelRule rule = new PrimaryPlanVersionDigestRequiredLabelRule("primary plan version digest needs a value");
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
