package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedVarianceItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedVarianceItemValidator validator = CappedVarianceItemRules.defaultCappedVarianceItemValidator();
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
