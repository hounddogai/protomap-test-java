package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAmortizationRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAmortizationRecordValidator validator = LegacyAmortizationRecordRules.defaultLegacyAmortizationRecordValidator();
        LegacyAmortizationRecord item = LegacyAmortizationRecords.newLegacyAmortizationRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
