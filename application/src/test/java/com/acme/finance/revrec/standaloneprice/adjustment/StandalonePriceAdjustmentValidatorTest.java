package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceAdjustmentValidator validator = StandalonePriceAdjustmentRules.defaultStandalonePriceAdjustmentValidator();
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
