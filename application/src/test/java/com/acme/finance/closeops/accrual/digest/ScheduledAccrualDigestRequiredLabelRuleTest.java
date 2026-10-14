package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAccrualDigestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledAccrualDigestRequiredLabelRule rule = new ScheduledAccrualDigestRequiredLabelRule("scheduled accrual digest needs a value");
        ScheduledAccrualDigest item = ScheduledAccrualDigests.newScheduledAccrualDigest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
