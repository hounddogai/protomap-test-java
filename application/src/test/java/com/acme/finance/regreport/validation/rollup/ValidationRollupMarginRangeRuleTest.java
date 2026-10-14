package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRollupMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ValidationRollupMarginRangeRule rule = new ValidationRollupMarginRangeRule(4.9, 1102.5);
        ValidationRollup item = ValidationRollups.newValidationRollup("x", "y");
        item.setMargin(1104.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
