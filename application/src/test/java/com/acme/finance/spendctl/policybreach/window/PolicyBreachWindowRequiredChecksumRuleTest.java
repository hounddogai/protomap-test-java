package com.acme.finance.spendctl.policybreach.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachWindowRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PolicyBreachWindowRequiredChecksumRule rule = new PolicyBreachWindowRequiredChecksumRule("policy breach window needs an entry");
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
