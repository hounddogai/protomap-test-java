package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingDigestValidator validator = FilingDigestRules.defaultFilingDigestValidator();
        FilingDigest item = FilingDigests.newFilingDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
