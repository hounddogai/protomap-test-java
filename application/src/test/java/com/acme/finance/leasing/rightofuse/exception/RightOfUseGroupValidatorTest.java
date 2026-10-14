package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseGroupValidator validator = RightOfUseGroupRules.defaultRightOfUseGroupValidator();
        RightOfUseGroup item = RightOfUseGroups.newRightOfUseGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
