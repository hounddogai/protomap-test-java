package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        HeadcountPlanPolicyChecksumLengthRule rule = new HeadcountPlanPolicyChecksumLengthRule(32);
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("x", "y");
        item.setChecksum("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
