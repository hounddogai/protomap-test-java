package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictBankStatementDraftRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        StrictBankStatementDraftRequiredCategoryRule rule = new StrictBankStatementDraftRequiredCategoryRule("strict bank statement draft needs a value");
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
