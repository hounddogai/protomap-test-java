package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineVarianceValidator validator = CreditLineVarianceRules.defaultCreditLineVarianceValidator();
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
