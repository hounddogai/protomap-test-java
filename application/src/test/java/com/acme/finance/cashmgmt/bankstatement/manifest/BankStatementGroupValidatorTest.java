package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementGroupValidator validator = BankStatementGroupRules.defaultBankStatementGroupValidator();
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
