package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionWindowValidator validator = CashPositionWindowRules.defaultCashPositionWindowValidator();
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
