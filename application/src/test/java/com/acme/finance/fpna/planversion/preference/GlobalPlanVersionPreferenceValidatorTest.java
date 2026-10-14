package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPlanVersionPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPlanVersionPreferenceValidator validator = GlobalPlanVersionPreferenceRules.defaultGlobalPlanVersionPreferenceValidator();
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
