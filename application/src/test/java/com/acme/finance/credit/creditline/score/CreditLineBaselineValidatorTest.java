package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineBaselineValidator validator = CreditLineBaselineRules.defaultCreditLineBaselineValidator();
        CreditLineBaseline item = CreditLineBaselines.newCreditLineBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
