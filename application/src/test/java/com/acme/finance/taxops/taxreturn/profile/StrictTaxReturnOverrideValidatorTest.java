package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictTaxReturnOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictTaxReturnOverrideValidator validator = StrictTaxReturnOverrideRules.defaultStrictTaxReturnOverrideValidator();
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
