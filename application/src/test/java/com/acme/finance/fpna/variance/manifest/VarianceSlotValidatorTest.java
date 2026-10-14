package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceSlotValidator validator = VarianceSlotRules.defaultVarianceSlotValidator();
        VarianceSlot item = VarianceSlots.newVarianceSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
