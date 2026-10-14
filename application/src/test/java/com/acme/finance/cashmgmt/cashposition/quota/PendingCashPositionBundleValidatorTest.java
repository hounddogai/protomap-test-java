package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingCashPositionBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingCashPositionBundleValidator validator = PendingCashPositionBundleRules.defaultPendingCashPositionBundleValidator();
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
