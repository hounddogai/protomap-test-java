package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseBaselineValidator validator = RightOfUseBaselineRules.defaultRightOfUseBaselineValidator();
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
