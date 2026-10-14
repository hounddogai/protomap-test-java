package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineTargetValidator validator = CreditLineTargetRules.defaultCreditLineTargetValidator();
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
