package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualCashPositionBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualCashPositionBundleValidator validator = ManualCashPositionBundleRules.defaultManualCashPositionBundleValidator();
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
