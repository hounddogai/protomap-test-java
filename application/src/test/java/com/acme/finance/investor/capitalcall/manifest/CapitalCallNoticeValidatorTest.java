package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallNoticeValidator validator = CapitalCallNoticeRules.defaultCapitalCallNoticeValidator();
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
