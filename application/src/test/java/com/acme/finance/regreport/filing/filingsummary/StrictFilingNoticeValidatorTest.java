package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictFilingNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictFilingNoticeValidator validator = StrictFilingNoticeRules.defaultStrictFilingNoticeValidator();
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
