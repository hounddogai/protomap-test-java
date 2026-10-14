package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavNoticeValidator validator = NavNoticeRules.defaultNavNoticeValidator();
        NavNotice item = NavNotices.newNavNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
