package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBankStatementQuotaRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        RegionalBankStatementQuotaRequiredChannelRule rule = new RegionalBankStatementQuotaRequiredChannelRule("regional bank statement quota needs an entry");
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
