package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AmortizationGroupRequiredTitleRule rule = new AmortizationGroupRequiredTitleRule("amortization group needs this field");
        AmortizationGroup item = AmortizationGroups.newAmortizationGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
