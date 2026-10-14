package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRuleCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        FilingRuleCounterpartyLengthRule rule = new FilingRuleCounterpartyLengthRule(80);
        FilingRule item = FilingRules.newFilingRule("x", "y");
        item.setCounterparty("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
