package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FilingRuleRequiredLabelRule rule = new FilingRuleRequiredLabelRule("filing rule needs an entry");
        FilingRule item = FilingRules.newFilingRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
