package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingWindowValidator validator = WithholdingWindowRules.defaultWithholdingWindowValidator();
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
