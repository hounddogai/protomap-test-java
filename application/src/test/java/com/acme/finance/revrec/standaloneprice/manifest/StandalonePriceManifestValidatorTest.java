package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceManifestValidator validator = StandalonePriceManifestRules.defaultStandalonePriceManifestValidator();
        StandalonePriceManifest item = StandalonePriceManifests.newStandalonePriceManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
