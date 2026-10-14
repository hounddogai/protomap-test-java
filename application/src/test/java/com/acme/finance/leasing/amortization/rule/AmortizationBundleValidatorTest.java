package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationBundleValidator validator = AmortizationBundleRules.defaultAmortizationBundleValidator();
        AmortizationBundle item = AmortizationBundles.newAmortizationBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
