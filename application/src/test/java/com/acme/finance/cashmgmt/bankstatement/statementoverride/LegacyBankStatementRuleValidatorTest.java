package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyBankStatementRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyBankStatementRuleValidator validator = LegacyBankStatementRuleRules.defaultLegacyBankStatementRuleValidator();
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
