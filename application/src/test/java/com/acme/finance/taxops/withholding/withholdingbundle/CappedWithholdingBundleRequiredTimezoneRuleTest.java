package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedWithholdingBundleRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        CappedWithholdingBundleRequiredTimezoneRule rule = new CappedWithholdingBundleRequiredTimezoneRule("capped withholding bundle needs an entry");
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
