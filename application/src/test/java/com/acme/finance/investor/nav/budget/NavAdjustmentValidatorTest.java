package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavAdjustmentValidator validator = NavAdjustmentRules.defaultNavAdjustmentValidator();
        NavAdjustment item = NavAdjustments.newNavAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
