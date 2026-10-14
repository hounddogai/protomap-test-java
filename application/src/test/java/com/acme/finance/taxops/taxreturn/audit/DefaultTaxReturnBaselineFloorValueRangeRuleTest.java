package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnBaselineFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        DefaultTaxReturnBaselineFloorValueRangeRule rule = new DefaultTaxReturnBaselineFloorValueRangeRule(5.7, 1536.2);
        DefaultTaxReturnBaseline item = DefaultTaxReturnBaselines.newDefaultTaxReturnBaseline("x", "y");
        item.setFloorValue(1537.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
