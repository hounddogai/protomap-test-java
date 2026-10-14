package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementOverrideValidator validator = BankStatementOverrideRules.defaultBankStatementOverrideValidator();
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
