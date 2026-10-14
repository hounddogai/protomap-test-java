package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedWithholdingBundleDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        CappedWithholdingBundleDurationMinutesRangeRule rule = new CappedWithholdingBundleDurationMinutesRangeRule(120, 255);
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("x", "y");
        item.setDurationMinutes(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
