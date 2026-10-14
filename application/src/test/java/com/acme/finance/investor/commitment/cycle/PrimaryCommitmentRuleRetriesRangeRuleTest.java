package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentRuleRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        PrimaryCommitmentRuleRetriesRangeRule rule = new PrimaryCommitmentRuleRetriesRangeRule(64, 86400);
        PrimaryCommitmentRule item = PrimaryCommitmentRules.newPrimaryCommitmentRule("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
