package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseQuotaRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        RightOfUseQuotaRequiredSummaryRule rule = new RightOfUseQuotaRequiredSummaryRule("right of use quota needs this field");
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
