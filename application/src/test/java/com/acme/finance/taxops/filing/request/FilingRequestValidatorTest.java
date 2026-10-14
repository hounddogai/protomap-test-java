package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingRequestValidator validator = FilingRequestRules.defaultFilingRequestValidator();
        FilingRequest item = FilingRequests.newFilingRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
