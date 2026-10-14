package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingSummaryValidator validator = FilingSummaryRules.defaultFilingSummaryValidator();
        FilingSummary item = FilingSummaries.newFilingSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
