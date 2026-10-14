package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedVarianceItemRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedVarianceItemRequiredCodeRule rule = new CappedVarianceItemRequiredCodeRule("capped variance item needs an entry");
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
