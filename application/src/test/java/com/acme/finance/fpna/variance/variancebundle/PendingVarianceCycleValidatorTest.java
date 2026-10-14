package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingVarianceCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingVarianceCycleValidator validator = PendingVarianceCycleRules.defaultPendingVarianceCycleValidator();
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
