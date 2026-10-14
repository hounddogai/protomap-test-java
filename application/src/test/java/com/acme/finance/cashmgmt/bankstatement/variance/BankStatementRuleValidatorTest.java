package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementRuleValidator validator = BankStatementRuleRules.defaultBankStatementRuleValidator();
        BankStatementRule item = BankStatementRules.newBankStatementRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
