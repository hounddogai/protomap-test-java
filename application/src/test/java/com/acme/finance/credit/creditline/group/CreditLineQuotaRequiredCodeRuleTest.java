package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineQuotaRequiredCodeRule rule = new CreditLineQuotaRequiredCodeRule("credit line quota needs a value");
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
