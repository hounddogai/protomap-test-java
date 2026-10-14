package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingStatutoryReturnThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingStatutoryReturnThresholdRequiredNameRule rule = new RollingStatutoryReturnThresholdRequiredNameRule("rolling statutory return threshold needs an entry");
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
