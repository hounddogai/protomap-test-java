package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnThresholdRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        StatutoryReturnThresholdRequiredCategoryRule rule = new StatutoryReturnThresholdRequiredCategoryRule("statutory return threshold needs an entry");
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
