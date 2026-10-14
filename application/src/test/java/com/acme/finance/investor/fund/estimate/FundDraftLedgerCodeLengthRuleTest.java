package com.acme.finance.investor.fund.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundDraftLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        FundDraftLedgerCodeLengthRule rule = new FundDraftLedgerCodeLengthRule(64);
        FundDraft item = FundDrafts.newFundDraft("x", "y");
        item.setLedgerCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
