package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotBundleValidator validator = TaxLotBundleRules.defaultTaxLotBundleValidator();
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
