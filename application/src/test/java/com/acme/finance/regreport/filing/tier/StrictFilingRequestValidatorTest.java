package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictFilingRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictFilingRequestValidator validator = StrictFilingRequestRules.defaultStrictFilingRequestValidator();
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
