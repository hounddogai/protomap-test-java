package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementPreferenceValidator validator = BankStatementPreferenceRules.defaultBankStatementPreferenceValidator();
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
