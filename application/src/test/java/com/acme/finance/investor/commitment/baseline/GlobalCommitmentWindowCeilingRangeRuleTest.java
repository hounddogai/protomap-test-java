package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCommitmentWindowCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        GlobalCommitmentWindowCeilingRangeRule rule = new GlobalCommitmentWindowCeilingRangeRule(3.0, 4784.4);
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("x", "y");
        item.setCeiling(4785.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
