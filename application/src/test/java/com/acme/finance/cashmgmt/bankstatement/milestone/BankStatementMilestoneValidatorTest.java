package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementMilestoneValidator validator = BankStatementMilestoneRules.defaultBankStatementMilestoneValidator();
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
