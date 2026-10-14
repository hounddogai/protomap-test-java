package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionLedgerRequiredCodeRule rule = new DistributionLedgerRequiredCodeRule("distribution ledger needs this field");
        DistributionLedger item = DistributionLedgers.newDistributionLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
