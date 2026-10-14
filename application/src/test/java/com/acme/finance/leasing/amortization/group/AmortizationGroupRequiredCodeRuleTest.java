package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationGroupRequiredCodeRule rule = new AmortizationGroupRequiredCodeRule("amortization group needs this field");
        AmortizationGroup item = AmortizationGroups.newAmortizationGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
