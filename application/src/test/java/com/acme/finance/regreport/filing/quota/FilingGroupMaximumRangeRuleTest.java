package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingGroupMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        FilingGroupMaximumRangeRule rule = new FilingGroupMaximumRangeRule(7.2, 989.6);
        FilingGroup item = FilingGroups.newFilingGroup("x", "y");
        item.setMaximum(991.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
