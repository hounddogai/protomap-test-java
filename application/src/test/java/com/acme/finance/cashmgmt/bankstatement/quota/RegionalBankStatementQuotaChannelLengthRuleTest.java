package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBankStatementQuotaChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        RegionalBankStatementQuotaChannelLengthRule rule = new RegionalBankStatementQuotaChannelLengthRule(3600);
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("x", "y");
        item.setChannel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
