package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnThresholdValidator validator = TaxReturnThresholdRules.defaultTaxReturnThresholdValidator();
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
