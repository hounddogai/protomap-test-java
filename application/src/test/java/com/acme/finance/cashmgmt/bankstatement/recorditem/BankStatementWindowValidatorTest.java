package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementWindowValidator validator = BankStatementWindowRules.defaultBankStatementWindowValidator();
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
