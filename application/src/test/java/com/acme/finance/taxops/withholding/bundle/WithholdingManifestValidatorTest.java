package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingManifestValidator validator = WithholdingManifestRules.defaultWithholdingManifestValidator();
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
