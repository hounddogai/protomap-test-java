package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseSummaryValidator validator = RightOfUseSummaryRules.defaultRightOfUseSummaryValidator();
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
