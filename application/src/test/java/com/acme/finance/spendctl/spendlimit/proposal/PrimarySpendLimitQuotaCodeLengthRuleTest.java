package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimarySpendLimitQuotaCodeLengthRule rule = new PrimarySpendLimitQuotaCodeLengthRule(80);
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
