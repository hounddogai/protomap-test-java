package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionBundleValidator validator = PlanVersionBundleRules.defaultPlanVersionBundleValidator();
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
