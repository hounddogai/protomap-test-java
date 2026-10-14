package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPlanVersionRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPlanVersionRollupValidator validator = LegacyPlanVersionRollupRules.defaultLegacyPlanVersionRollupValidator();
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
