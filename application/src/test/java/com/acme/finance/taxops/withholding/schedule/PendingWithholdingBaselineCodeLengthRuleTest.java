package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingWithholdingBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingWithholdingBaselineCodeLengthRule rule = new PendingWithholdingBaselineCodeLengthRule(80);
        PendingWithholdingBaseline item = PendingWithholdingBaselines.newPendingWithholdingBaseline("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
