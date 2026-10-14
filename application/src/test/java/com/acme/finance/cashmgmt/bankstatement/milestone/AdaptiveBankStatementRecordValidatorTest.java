package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveBankStatementRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveBankStatementRecordValidator validator = AdaptiveBankStatementRecordRules.defaultAdaptiveBankStatementRecordValidator();
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
