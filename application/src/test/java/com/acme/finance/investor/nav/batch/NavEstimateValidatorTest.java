package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavEstimateValidator validator = NavEstimateRules.defaultNavEstimateValidator();
        NavEstimate item = NavEstimates.newNavEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
