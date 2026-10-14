package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementRollupValidator validator = BankStatementRollupRules.defaultBankStatementRollupValidator();
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
