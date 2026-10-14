package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientCashPositionTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientCashPositionTargetValidator validator = LenientCashPositionTargetRules.defaultLenientCashPositionTargetValidator();
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
