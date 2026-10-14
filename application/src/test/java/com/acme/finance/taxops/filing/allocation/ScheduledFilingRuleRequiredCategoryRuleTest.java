package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledFilingRuleRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ScheduledFilingRuleRequiredCategoryRule rule = new ScheduledFilingRuleRequiredCategoryRule("scheduled filing rule needs this field");
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
