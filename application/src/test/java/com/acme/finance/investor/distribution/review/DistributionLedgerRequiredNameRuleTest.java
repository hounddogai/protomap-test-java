package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DistributionLedgerRequiredNameRule rule = new DistributionLedgerRequiredNameRule("distribution ledger needs an entry");
        DistributionLedger item = DistributionLedgers.newDistributionLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
