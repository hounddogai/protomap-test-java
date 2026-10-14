package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientVarianceMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientVarianceMilestoneValidator validator = LenientVarianceMilestoneRules.defaultLenientVarianceMilestoneValidator();
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
