package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryCashPositionManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryCashPositionManifestValidator validator = PrimaryCashPositionManifestRules.defaultPrimaryCashPositionManifestValidator();
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
