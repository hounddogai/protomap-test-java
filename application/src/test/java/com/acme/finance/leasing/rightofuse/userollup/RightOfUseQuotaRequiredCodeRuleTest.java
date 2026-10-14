package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseQuotaRequiredCodeRule rule = new RightOfUseQuotaRequiredCodeRule("right of use quota needs this field");
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
