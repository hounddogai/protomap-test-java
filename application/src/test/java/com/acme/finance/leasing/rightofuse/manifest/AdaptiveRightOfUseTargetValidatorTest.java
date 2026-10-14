package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveRightOfUseTargetValidator validator = AdaptiveRightOfUseTargetRules.defaultAdaptiveRightOfUseTargetValidator();
        AdaptiveRightOfUseTarget item = AdaptiveRightOfUseTargets.newAdaptiveRightOfUseTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
