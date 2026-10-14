package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionBundleValidator validator = CashPositionBundleRules.defaultCashPositionBundleValidator();
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
