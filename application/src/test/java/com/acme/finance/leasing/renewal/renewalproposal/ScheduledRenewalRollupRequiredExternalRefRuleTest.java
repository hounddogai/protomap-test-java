package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ScheduledRenewalRollupRequiredExternalRefRule rule = new ScheduledRenewalRollupRequiredExternalRefRule("scheduled renewal rollup needs a value");
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
