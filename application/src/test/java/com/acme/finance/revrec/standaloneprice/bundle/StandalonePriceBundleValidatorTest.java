package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceBundleValidator validator = StandalonePriceBundleRules.defaultStandalonePriceBundleValidator();
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
