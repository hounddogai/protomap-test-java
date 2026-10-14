package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceTemplateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VarianceTemplateTitleLengthRule rule = new VarianceTemplateTitleLengthRule(16);
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
