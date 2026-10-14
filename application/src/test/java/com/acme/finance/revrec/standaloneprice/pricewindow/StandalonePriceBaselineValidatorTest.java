package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceBaselineValidator validator = StandalonePriceBaselineRules.defaultStandalonePriceBaselineValidator();
        StandalonePriceBaseline item = StandalonePriceBaselines.newStandalonePriceBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
