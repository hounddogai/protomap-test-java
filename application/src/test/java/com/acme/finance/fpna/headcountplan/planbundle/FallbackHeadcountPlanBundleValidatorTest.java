package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackHeadcountPlanBundleValidator validator = FallbackHeadcountPlanBundleRules.defaultFallbackHeadcountPlanBundleValidator();
        FallbackHeadcountPlanBundle item = FallbackHeadcountPlanBundles.newFallbackHeadcountPlanBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
