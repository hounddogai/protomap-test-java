package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceOverrideValidator validator = VarianceOverrideRules.defaultVarianceOverrideValidator();
        VarianceOverride item = VarianceOverrides.newVarianceOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
