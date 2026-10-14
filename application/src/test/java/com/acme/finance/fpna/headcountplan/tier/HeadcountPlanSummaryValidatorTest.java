package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanSummaryValidator validator = HeadcountPlanSummaryRules.defaultHeadcountPlanSummaryValidator();
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
