package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCreditLineScoreApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        ManualCreditLineScoreApprovalLimitRangeRule rule = new ManualCreditLineScoreApprovalLimitRangeRule(5.4, 4474.0);
        ManualCreditLineScore item = ManualCreditLineScores.newManualCreditLineScore("x", "y");
        item.setApprovalLimit(4475.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
