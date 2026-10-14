package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotTargetRequiredCodeRule rule = new TaxLotTargetRequiredCodeRule("tax lot target needs an entry");
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
