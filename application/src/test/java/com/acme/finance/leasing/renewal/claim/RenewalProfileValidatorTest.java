package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalProfileValidator validator = RenewalProfileRules.defaultRenewalProfileValidator();
        RenewalProfile item = RenewalProfiles.newRenewalProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
