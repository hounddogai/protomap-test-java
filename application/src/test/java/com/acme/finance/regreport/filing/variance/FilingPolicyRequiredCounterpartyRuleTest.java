package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingPolicyRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        FilingPolicyRequiredCounterpartyRule rule = new FilingPolicyRequiredCounterpartyRule("filing policy needs a value");
        FilingPolicy item = FilingPolicies.newFilingPolicy("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
