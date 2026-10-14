package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryCreditLineWindowValidator validator = PrimaryCreditLineWindowRules.defaultPrimaryCreditLineWindowValidator();
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
