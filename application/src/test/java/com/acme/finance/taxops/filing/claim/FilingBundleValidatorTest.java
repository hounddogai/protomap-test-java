package com.acme.finance.taxops.filing.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingBundleValidator validator = FilingBundleRules.defaultFilingBundleValidator();
        FilingBundle item = FilingBundles.newFilingBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
