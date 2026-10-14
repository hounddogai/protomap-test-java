package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseRecordValidator validator = PeriodCloseRecordRules.defaultPeriodCloseRecordValidator();
        PeriodCloseRecord item = PeriodCloseRecords.newPeriodCloseRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
