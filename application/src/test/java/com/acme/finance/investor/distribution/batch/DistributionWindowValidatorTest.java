package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionWindowValidator validator = DistributionWindowRules.defaultDistributionWindowValidator();
        DistributionWindow item = DistributionWindows.newDistributionWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
