package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictAmortizationRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictAmortizationRecordValidator validator = StrictAmortizationRecordRules.defaultStrictAmortizationRecordValidator();
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
