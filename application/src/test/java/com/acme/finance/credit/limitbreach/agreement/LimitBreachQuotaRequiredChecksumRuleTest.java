package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachQuotaRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LimitBreachQuotaRequiredChecksumRule rule = new LimitBreachQuotaRequiredChecksumRule("limit breach quota needs this field");
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
