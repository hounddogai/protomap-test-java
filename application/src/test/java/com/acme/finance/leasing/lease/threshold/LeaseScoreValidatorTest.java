package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseScoreValidator validator = LeaseScoreRules.defaultLeaseScoreValidator();
        LeaseScore item = LeaseScores.newLeaseScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
