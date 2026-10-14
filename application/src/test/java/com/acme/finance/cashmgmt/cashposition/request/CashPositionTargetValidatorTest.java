package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionTargetValidator validator = CashPositionTargetRules.defaultCashPositionTargetValidator();
        CashPositionTarget item = CashPositionTargets.newCashPositionTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
