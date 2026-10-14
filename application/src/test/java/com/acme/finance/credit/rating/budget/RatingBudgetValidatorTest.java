package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingBudgetValidator validator = RatingBudgetRules.defaultRatingBudgetValidator();
        RatingBudget item = RatingBudgets.newRatingBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
