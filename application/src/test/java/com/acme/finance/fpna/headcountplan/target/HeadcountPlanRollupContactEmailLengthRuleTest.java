package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanRollupContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        HeadcountPlanRollupContactEmailLengthRule rule = new HeadcountPlanRollupContactEmailLengthRule(32);
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("x", "y");
        item.setContactEmail("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
