package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleClaimRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        ScheduleClaimRequiredChecksumRule rule = new ScheduleClaimRequiredChecksumRule("schedule claim needs an entry");
        ScheduleClaim item = ScheduleClaims.newScheduleClaim("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
