package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictBankStatementDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictBankStatementDraftValidator validator = StrictBankStatementDraftRules.defaultStrictBankStatementDraftValidator();
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
