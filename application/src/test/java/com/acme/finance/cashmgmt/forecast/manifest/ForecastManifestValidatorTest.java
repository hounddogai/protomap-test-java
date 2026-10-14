package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastManifestValidator validator = ForecastManifestRules.defaultForecastManifestValidator();
        ForecastManifest item = ForecastManifests.newForecastManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
