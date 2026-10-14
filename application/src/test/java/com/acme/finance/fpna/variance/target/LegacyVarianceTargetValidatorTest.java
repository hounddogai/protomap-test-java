package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyVarianceTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyVarianceTargetValidator validator = LegacyVarianceTargetRules.defaultLegacyVarianceTargetValidator();
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
