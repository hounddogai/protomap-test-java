package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseQuotaRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        PrimaryRightOfUseQuotaRequiredSummaryRule rule = new PrimaryRightOfUseQuotaRequiredSummaryRule("primary right of use quota needs this field");
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
