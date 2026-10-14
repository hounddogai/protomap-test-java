package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseQuotaSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        PrimaryRightOfUseQuotaSummaryLengthRule rule = new PrimaryRightOfUseQuotaSummaryLengthRule(64);
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("x", "y");
        item.setSummary("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
