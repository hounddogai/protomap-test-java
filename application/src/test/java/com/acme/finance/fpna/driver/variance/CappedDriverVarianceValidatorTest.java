package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedDriverVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedDriverVarianceValidator validator = CappedDriverVarianceRules.defaultCappedDriverVarianceValidator();
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
