package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryCommitmentRuleRequiredTitleRule rule = new PrimaryCommitmentRuleRequiredTitleRule("primary commitment rule needs a value");
        PrimaryCommitmentRule item = PrimaryCommitmentRules.newPrimaryCommitmentRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
