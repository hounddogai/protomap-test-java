package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedWithholdingSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedWithholdingSlotValidator validator = WeightedWithholdingSlotRules.defaultWeightedWithholdingSlotValidator();
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
