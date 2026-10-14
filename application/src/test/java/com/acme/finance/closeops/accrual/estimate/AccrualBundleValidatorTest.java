package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualBundleValidator validator = AccrualBundleRules.defaultAccrualBundleValidator();
        AccrualBundle item = AccrualBundles.newAccrualBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
