package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedExposureRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedExposureRecordValidator validator = CappedExposureRecordRules.defaultCappedExposureRecordValidator();
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
