package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPlanVersionProfileLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedPlanVersionProfileLabelLengthRule rule = new CappedPlanVersionProfileLabelLengthRule(64);
        CappedPlanVersionProfile item = CappedPlanVersionProfiles.newCappedPlanVersionProfile("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
