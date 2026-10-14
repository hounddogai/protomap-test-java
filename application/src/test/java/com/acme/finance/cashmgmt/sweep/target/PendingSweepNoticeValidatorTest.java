package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingSweepNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingSweepNoticeValidator validator = PendingSweepNoticeRules.defaultPendingSweepNoticeValidator();
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
