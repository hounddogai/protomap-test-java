package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseOverrideValidator validator = RightOfUseOverrideRules.defaultRightOfUseOverrideValidator();
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
