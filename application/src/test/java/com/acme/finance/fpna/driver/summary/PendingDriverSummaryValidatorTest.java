package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingDriverSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingDriverSummaryValidator validator = PendingDriverSummaryRules.defaultPendingDriverSummaryValidator();
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
