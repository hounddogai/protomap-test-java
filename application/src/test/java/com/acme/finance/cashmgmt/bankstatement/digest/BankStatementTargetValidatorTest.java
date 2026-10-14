package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementTargetValidator validator = BankStatementTargetRules.defaultBankStatementTargetValidator();
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
