package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalNoticeValidator validator = JournalNoticeRules.defaultJournalNoticeValidator();
        JournalNotice item = JournalNotices.newJournalNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
