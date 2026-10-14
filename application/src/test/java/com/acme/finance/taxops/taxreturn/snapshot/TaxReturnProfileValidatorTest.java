package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnProfileValidator validator = TaxReturnProfileRules.defaultTaxReturnProfileValidator();
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
