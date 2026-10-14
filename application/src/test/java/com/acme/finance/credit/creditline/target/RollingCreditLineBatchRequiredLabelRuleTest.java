package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCreditLineBatchRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingCreditLineBatchRequiredLabelRule rule = new RollingCreditLineBatchRequiredLabelRule("rolling credit line batch needs this field");
        RollingCreditLineBatch item = RollingCreditLineBatches.newRollingCreditLineBatch("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
