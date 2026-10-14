package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnBaselineRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        DefaultTaxReturnBaselineRequiredSourceRule rule = new DefaultTaxReturnBaselineRequiredSourceRule("default tax return baseline needs an entry");
        DefaultTaxReturnBaseline item = DefaultTaxReturnBaselines.newDefaultTaxReturnBaseline("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
