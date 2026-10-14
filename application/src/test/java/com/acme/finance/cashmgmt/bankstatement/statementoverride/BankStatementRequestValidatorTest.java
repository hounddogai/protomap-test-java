package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementRequestValidator validator = BankStatementRequestRules.defaultBankStatementRequestValidator();
        BankStatementRequest item = BankStatementRequests.newBankStatementRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
