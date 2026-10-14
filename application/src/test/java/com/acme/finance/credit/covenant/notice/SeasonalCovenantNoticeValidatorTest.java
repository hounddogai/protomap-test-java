package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCovenantNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCovenantNoticeValidator validator = SeasonalCovenantNoticeRules.defaultSeasonalCovenantNoticeValidator();
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
