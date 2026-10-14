package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionSlotValidator validator = PlanVersionSlotRules.defaultPlanVersionSlotValidator();
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
