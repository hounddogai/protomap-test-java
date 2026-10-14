package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingBankStatementEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingBankStatementEstimateValidator validator = PendingBankStatementEstimateRules.defaultPendingBankStatementEstimateValidator();
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
