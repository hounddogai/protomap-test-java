package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRuleSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        BankStatementRuleSegmentLengthRule rule = new BankStatementRuleSegmentLengthRule(80);
        BankStatementRule item = BankStatementRules.newBankStatementRule("x", "y");
        item.setSegment("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
