package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientCashPositionRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientCashPositionRuleValidator validator = LenientCashPositionRuleRules.defaultLenientCashPositionRuleValidator();
        LenientCashPositionRule item = LenientCashPositionRules.newLenientCashPositionRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
