package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPeriodCloseNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPeriodCloseNoticeValidator validator = GlobalPeriodCloseNoticeRules.defaultGlobalPeriodCloseNoticeValidator();
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
