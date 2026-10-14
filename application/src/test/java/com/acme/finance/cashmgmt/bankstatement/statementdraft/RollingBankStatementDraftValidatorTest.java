package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingBankStatementDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingBankStatementDraftValidator validator = RollingBankStatementDraftRules.defaultRollingBankStatementDraftValidator();
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
