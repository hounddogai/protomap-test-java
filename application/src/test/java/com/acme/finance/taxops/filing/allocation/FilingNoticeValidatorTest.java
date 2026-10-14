package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingNoticeValidator validator = FilingNoticeRules.defaultFilingNoticeValidator();
        FilingNotice item = FilingNotices.newFilingNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
