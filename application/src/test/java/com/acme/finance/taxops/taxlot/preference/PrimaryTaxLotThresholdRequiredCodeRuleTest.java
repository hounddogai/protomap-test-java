package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTaxLotThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryTaxLotThresholdRequiredCodeRule rule = new PrimaryTaxLotThresholdRequiredCodeRule("primary tax lot threshold needs this field");
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
