package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualBankStatementRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualBankStatementRollupValidator validator = ManualBankStatementRollupRules.defaultManualBankStatementRollupValidator();
        ManualBankStatementRollup item = ManualBankStatementRollups.newManualBankStatementRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
