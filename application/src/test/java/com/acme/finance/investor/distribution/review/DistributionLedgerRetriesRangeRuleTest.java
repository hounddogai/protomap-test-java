package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionLedgerRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        DistributionLedgerRetriesRangeRule rule = new DistributionLedgerRetriesRangeRule(32, 3600);
        DistributionLedger item = DistributionLedgers.newDistributionLedger("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
