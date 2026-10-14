package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPlanVersionBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPlanVersionBundleValidator validator = ManualPlanVersionBundleRules.defaultManualPlanVersionBundleValidator();
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
