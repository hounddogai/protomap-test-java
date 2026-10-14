package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTaxLotThresholdRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryTaxLotThresholdRequiredTitleRule rule = new PrimaryTaxLotThresholdRequiredTitleRule("primary tax lot threshold needs a value");
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
