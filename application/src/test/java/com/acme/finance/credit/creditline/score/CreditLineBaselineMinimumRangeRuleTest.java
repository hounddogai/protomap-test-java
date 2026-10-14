package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineBaselineMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        CreditLineBaselineMinimumRangeRule rule = new CreditLineBaselineMinimumRangeRule(2.0, 2716.5);
        CreditLineBaseline item = CreditLineBaselines.newCreditLineBaseline("x", "y");
        item.setMinimum(2718.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
