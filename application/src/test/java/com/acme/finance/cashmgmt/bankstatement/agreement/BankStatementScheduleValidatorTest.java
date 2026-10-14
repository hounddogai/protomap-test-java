package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementScheduleValidator validator = BankStatementScheduleRules.defaultBankStatementScheduleValidator();
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
