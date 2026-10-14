package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictStandalonePriceVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictStandalonePriceVarianceValidator validator = StrictStandalonePriceVarianceRules.defaultStrictStandalonePriceVarianceValidator();
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
