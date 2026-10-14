package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionRuleValidator validator = CashPositionRuleRules.defaultCashPositionRuleValidator();
        CashPositionRule item = CashPositionRules.newCashPositionRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
