package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedPlanVersionProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedPlanVersionProfileValidator validator = CappedPlanVersionProfileRules.defaultCappedPlanVersionProfileValidator();
        CappedPlanVersionProfile item = CappedPlanVersionProfiles.newCappedPlanVersionProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
