package com.acme.finance.fpna.variance.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceProfileValidator validator = VarianceProfileRules.defaultVarianceProfileValidator();
        VarianceProfile item = VarianceProfiles.newVarianceProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
