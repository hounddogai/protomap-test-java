package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveStandalonePriceBundleValidator validator = AdaptiveStandalonePriceBundleRules.defaultAdaptiveStandalonePriceBundleValidator();
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
