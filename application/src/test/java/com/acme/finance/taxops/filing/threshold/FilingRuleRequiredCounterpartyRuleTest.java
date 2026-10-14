package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRuleRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        FilingRuleRequiredCounterpartyRule rule = new FilingRuleRequiredCounterpartyRule("filing rule needs an entry");
        FilingRule item = FilingRules.newFilingRule("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
