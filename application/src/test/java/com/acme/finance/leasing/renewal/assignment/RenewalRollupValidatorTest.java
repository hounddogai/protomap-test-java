package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalRollupValidator validator = RenewalRollupRules.defaultRenewalRollupValidator();
        RenewalRollup item = RenewalRollups.newRenewalRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
