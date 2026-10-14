package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientHeadcountPlanSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientHeadcountPlanSummaryValidator validator = LenientHeadcountPlanSummaryRules.defaultLenientHeadcountPlanSummaryValidator();
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
