package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedWithholdingBundleRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        CappedWithholdingBundleRequiredSourceRule rule = new CappedWithholdingBundleRequiredSourceRule("capped withholding bundle needs a value");
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
