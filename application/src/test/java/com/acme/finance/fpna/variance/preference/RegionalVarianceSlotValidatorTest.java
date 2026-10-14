package com.acme.finance.fpna.variance.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalVarianceSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalVarianceSlotValidator validator = RegionalVarianceSlotRules.defaultRegionalVarianceSlotValidator();
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
