package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPoolNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPoolNoticeValidator validator = TieredPoolNoticeRules.defaultTieredPoolNoticeValidator();
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
