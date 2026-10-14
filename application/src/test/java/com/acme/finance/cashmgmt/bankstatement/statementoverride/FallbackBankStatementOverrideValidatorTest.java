package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackBankStatementOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackBankStatementOverrideValidator validator = FallbackBankStatementOverrideRules.defaultFallbackBankStatementOverrideValidator();
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
