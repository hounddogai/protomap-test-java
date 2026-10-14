package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxLotTargetCodeLengthRule rule = new TaxLotTargetCodeLengthRule(64);
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
