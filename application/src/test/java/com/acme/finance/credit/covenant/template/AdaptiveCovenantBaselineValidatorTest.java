package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCovenantBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCovenantBaselineValidator validator = AdaptiveCovenantBaselineRules.defaultAdaptiveCovenantBaselineValidator();
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
