package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationRuleRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        RegionalAllocationRuleRequiredPhoneRule rule = new RegionalAllocationRuleRequiredPhoneRule("regional allocation rule needs a value");
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
