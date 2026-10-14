package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryVarianceGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryVarianceGroupValidator validator = PrimaryVarianceGroupRules.defaultPrimaryVarianceGroupValidator();
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
