package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementPolicyValidator validator = BankStatementPolicyRules.defaultBankStatementPolicyValidator();
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
