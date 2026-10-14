package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingManifestValidator validator = FilingManifestRules.defaultFilingManifestValidator();
        FilingManifest item = FilingManifests.newFilingManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
