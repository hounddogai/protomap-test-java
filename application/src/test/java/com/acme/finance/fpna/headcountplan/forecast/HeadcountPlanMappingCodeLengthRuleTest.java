package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        HeadcountPlanMappingCodeLengthRule rule = new HeadcountPlanMappingCodeLengthRule(16);
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
