package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedFilingBaselineRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        CappedFilingBaselineRequiredGlAccountRule rule = new CappedFilingBaselineRequiredGlAccountRule("capped filing baseline needs this field");
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
