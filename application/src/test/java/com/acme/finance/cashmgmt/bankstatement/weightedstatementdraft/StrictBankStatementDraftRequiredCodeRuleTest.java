package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictBankStatementDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictBankStatementDraftRequiredCodeRule rule = new StrictBankStatementDraftRequiredCodeRule("strict bank statement draft needs a value");
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
