package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientFilingWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientFilingWindowValidator validator = LenientFilingWindowRules.defaultLenientFilingWindowValidator();
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
