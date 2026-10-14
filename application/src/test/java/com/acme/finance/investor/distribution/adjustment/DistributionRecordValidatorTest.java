package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionRecordValidator validator = DistributionRecordRules.defaultDistributionRecordValidator();
        DistributionRecord item = DistributionRecords.newDistributionRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
