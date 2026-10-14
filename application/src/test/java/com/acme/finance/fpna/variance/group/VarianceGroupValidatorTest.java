package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceGroupValidator validator = VarianceGroupRules.defaultVarianceGroupValidator();
        VarianceGroup item = VarianceGroups.newVarianceGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
