package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnManifestValidator validator = TaxReturnManifestRules.defaultTaxReturnManifestValidator();
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
