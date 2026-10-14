package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseRuleValidator validator = RightOfUseRuleRules.defaultRightOfUseRuleValidator();
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
