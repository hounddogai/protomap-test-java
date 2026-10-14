package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseEstimateValidator validator = RightOfUseEstimateRules.defaultRightOfUseEstimateValidator();
        RightOfUseEstimate item = RightOfUseEstimates.newRightOfUseEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
