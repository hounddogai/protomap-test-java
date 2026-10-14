package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleClaimRequiredCodeRule rule = new ScheduleClaimRequiredCodeRule("schedule claim needs a value");
        ScheduleClaim item = ScheduleClaims.newScheduleClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
