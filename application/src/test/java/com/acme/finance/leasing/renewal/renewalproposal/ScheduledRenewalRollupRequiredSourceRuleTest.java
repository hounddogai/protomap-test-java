package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        ScheduledRenewalRollupRequiredSourceRule rule = new ScheduledRenewalRollupRequiredSourceRule("scheduled renewal rollup needs this field");
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
