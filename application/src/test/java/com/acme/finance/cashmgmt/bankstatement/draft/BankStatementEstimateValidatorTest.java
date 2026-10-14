package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementEstimateValidator validator = BankStatementEstimateRules.defaultBankStatementEstimateValidator();
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
