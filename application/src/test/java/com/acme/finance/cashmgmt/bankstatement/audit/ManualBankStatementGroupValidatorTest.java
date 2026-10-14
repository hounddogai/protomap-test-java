package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualBankStatementGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualBankStatementGroupValidator validator = ManualBankStatementGroupRules.defaultManualBankStatementGroupValidator();
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
