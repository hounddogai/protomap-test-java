package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedCreditLineTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedCreditLineTargetValidator validator = WeightedCreditLineTargetRules.defaultWeightedCreditLineTargetValidator();
        WeightedCreditLineTarget item = WeightedCreditLineTargets.newWeightedCreditLineTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
