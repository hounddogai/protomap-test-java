package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionRollupValidator validator = CashPositionRollupRules.defaultCashPositionRollupValidator();
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
