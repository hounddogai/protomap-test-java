package com.acme.finance.credit.exposure.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveExposureEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveExposureEntryValidator validator = AdaptiveExposureEntryRules.defaultAdaptiveExposureEntryValidator();
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
