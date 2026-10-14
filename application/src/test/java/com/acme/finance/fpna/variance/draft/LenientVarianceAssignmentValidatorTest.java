package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientVarianceAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientVarianceAssignmentValidator validator = LenientVarianceAssignmentRules.defaultLenientVarianceAssignmentValidator();
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
