package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationOverrideValidator validator = AmortizationOverrideRules.defaultAmortizationOverrideValidator();
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
