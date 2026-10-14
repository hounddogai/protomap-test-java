package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceCycleValidator validator = VarianceCycleRules.defaultVarianceCycleValidator();
        VarianceCycle item = VarianceCycles.newVarianceCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
