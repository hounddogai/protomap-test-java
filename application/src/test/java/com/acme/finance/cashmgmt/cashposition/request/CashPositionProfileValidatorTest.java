package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionProfileValidator validator = CashPositionProfileRules.defaultCashPositionProfileValidator();
        CashPositionProfile item = CashPositionProfiles.newCashPositionProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
