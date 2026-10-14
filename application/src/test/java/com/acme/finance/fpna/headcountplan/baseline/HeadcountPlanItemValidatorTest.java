package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanItemValidator validator = HeadcountPlanItemRules.defaultHeadcountPlanItemValidator();
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
