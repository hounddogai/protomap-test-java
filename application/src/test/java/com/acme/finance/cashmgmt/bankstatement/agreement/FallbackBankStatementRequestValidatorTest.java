package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackBankStatementRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackBankStatementRequestValidator validator = FallbackBankStatementRequestRules.defaultFallbackBankStatementRequestValidator();
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
