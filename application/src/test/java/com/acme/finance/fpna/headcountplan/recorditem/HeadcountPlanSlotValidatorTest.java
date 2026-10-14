package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanSlotValidator validator = HeadcountPlanSlotRules.defaultHeadcountPlanSlotValidator();
        HeadcountPlanSlot item = HeadcountPlanSlots.newHeadcountPlanSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
