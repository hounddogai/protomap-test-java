package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFundTierRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RollingFundTierRevisionRangeRule rule = new RollingFundTierRevisionRangeRule(120, 86400);
        RollingFundTier item = RollingFundTiers.newRollingFundTier("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
