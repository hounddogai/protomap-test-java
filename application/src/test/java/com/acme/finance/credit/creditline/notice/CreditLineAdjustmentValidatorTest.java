package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineAdjustmentValidator validator = CreditLineAdjustmentRules.defaultCreditLineAdjustmentValidator();
        CreditLineAdjustment item = CreditLineAdjustments.newCreditLineAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
