package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledRenewalRollupRequiredCodeRule rule = new ScheduledRenewalRollupRequiredCodeRule("scheduled renewal rollup needs an entry");
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
