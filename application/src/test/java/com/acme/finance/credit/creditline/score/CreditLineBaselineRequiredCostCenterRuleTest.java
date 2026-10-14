package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineBaselineRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        CreditLineBaselineRequiredCostCenterRule rule = new CreditLineBaselineRequiredCostCenterRule("credit line baseline needs this field");
        CreditLineBaseline item = CreditLineBaselines.newCreditLineBaseline("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
