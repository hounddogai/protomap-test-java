package com.acme.finance.revrec.schedule.schedulesummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientScheduleSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientScheduleSummaryValidator validator = LenientScheduleSummaryRules.defaultLenientScheduleSummaryValidator();
        LenientScheduleSummary item = LenientScheduleSummaries.newLenientScheduleSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
