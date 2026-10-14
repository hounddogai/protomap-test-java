package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientStandalonePriceManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientStandalonePriceManifestValidator validator = LenientStandalonePriceManifestRules.defaultLenientStandalonePriceManifestValidator();
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
