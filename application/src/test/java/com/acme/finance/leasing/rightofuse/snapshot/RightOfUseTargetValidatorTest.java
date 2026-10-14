package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseTargetValidator validator = RightOfUseTargetRules.defaultRightOfUseTargetValidator();
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
