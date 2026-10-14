package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingRollupCodeLengthRule rule = new WithholdingRollupCodeLengthRule(255);
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
