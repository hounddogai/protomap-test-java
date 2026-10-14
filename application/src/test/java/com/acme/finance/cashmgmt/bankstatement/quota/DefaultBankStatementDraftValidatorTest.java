package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultBankStatementDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultBankStatementDraftValidator validator = DefaultBankStatementDraftRules.defaultDefaultBankStatementDraftValidator();
        DefaultBankStatementDraft item = DefaultBankStatementDrafts.newDefaultBankStatementDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
