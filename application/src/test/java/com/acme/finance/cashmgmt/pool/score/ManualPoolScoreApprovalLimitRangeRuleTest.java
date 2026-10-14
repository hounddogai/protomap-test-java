package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPoolScoreApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        ManualPoolScoreApprovalLimitRangeRule rule = new ManualPoolScoreApprovalLimitRangeRule(0.5, 2011.4);
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("x", "y");
        item.setApprovalLimit(2012.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
