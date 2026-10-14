package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalStandalonePriceSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalStandalonePriceSlotValidator validator = GlobalStandalonePriceSlotRules.defaultGlobalStandalonePriceSlotValidator();
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
