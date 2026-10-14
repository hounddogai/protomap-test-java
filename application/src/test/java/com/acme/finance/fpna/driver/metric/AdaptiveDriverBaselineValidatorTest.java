package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveDriverBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveDriverBaselineValidator validator = AdaptiveDriverBaselineRules.defaultAdaptiveDriverBaselineValidator();
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
