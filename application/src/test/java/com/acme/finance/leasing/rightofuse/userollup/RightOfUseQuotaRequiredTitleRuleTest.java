package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseQuotaRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RightOfUseQuotaRequiredTitleRule rule = new RightOfUseQuotaRequiredTitleRule("right of use quota needs an entry");
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
