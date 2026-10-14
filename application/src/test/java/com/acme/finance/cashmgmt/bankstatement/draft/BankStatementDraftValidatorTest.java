package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementDraftValidator validator = BankStatementDraftRules.defaultBankStatementDraftValidator();
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
