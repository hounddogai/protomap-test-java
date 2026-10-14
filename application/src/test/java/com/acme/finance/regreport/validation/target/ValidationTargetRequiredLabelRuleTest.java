package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ValidationTargetRequiredLabelRule rule = new ValidationTargetRequiredLabelRule("validation target needs a value");
        ValidationTarget item = ValidationTargets.newValidationTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
