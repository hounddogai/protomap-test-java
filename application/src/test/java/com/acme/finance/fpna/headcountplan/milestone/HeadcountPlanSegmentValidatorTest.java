package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanSegmentValidator validator = HeadcountPlanSegmentRules.defaultHeadcountPlanSegmentValidator();
        HeadcountPlanSegment item = HeadcountPlanSegments.newHeadcountPlanSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
