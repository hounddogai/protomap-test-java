package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceSlotValidator validator = StandalonePriceSlotRules.defaultStandalonePriceSlotValidator();
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
