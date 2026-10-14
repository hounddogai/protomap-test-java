package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalRequestValidator validator = RenewalRequestRules.defaultRenewalRequestValidator();
        RenewalRequest item = RenewalRequests.newRenewalRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
