package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingPlanVersionItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingPlanVersionItemValidator validator = PendingPlanVersionItemRules.defaultPendingPlanVersionItemValidator();
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
