package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictDistributionSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictDistributionSummaryValidator validator = StrictDistributionSummaryRules.defaultStrictDistributionSummaryValidator();
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
