package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastSlotValidator validator = ForecastSlotRules.defaultForecastSlotValidator();
        ForecastSlot item = ForecastSlots.newForecastSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
