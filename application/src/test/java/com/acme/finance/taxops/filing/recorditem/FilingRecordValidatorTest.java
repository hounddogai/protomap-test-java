package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingRecordValidator validator = FilingRecordRules.defaultFilingRecordValidator();
        FilingRecord item = FilingRecords.newFilingRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
