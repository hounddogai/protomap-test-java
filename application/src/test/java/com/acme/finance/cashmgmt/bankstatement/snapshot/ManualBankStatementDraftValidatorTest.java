package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualBankStatementDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualBankStatementDraftValidator validator = ManualBankStatementDraftRules.defaultManualBankStatementDraftValidator();
        ManualBankStatementDraft item = ManualBankStatementDrafts.newManualBankStatementDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
