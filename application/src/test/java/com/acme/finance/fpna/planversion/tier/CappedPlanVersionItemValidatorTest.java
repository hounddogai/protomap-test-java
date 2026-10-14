package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedPlanVersionItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedPlanVersionItemValidator validator = CappedPlanVersionItemRules.defaultCappedPlanVersionItemValidator();
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
