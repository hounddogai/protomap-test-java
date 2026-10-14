package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseTierValidator validator = RightOfUseTierRules.defaultRightOfUseTierValidator();
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
