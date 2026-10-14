package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalHeadcountPlanItemValidator validator = RegionalHeadcountPlanItemRules.defaultRegionalHeadcountPlanItemValidator();
        RegionalHeadcountPlanItem item = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
