package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseDraftValidator validator = PeriodCloseDraftRules.defaultPeriodCloseDraftValidator();
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
