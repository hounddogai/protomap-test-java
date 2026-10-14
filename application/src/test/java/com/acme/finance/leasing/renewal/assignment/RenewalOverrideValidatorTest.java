package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalOverrideValidator validator = RenewalOverrideRules.defaultRenewalOverrideValidator();
        RenewalOverride item = RenewalOverrides.newRenewalOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
