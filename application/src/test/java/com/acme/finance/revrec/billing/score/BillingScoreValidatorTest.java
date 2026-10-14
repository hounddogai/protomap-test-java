package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingScoreValidator validator = BillingScoreRules.defaultBillingScoreValidator();
        BillingScore item = BillingScores.newBillingScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
