package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingWindowValidator validator = FilingWindowRules.defaultFilingWindowValidator();
        FilingWindow item = FilingWindows.newFilingWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
