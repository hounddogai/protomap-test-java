package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineQuotaRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CreditLineQuotaRequiredTitleRule rule = new CreditLineQuotaRequiredTitleRule("credit line quota needs this field");
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
