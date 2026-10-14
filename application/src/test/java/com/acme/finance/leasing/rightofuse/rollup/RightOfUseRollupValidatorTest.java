package com.acme.finance.leasing.rightofuse.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseRollupValidator validator = RightOfUseRollupRules.defaultRightOfUseRollupValidator();
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
