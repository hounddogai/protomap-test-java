package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedVarianceItemRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CappedVarianceItemRequiredNameRule rule = new CappedVarianceItemRequiredNameRule("capped variance item needs this field");
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
