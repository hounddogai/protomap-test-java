package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceGroupDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        VarianceGroupDiscountRangeRule rule = new VarianceGroupDiscountRangeRule(1.2, 4090.5);
        VarianceGroup item = VarianceGroups.newVarianceGroup("x", "y");
        item.setDiscount(4092.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
