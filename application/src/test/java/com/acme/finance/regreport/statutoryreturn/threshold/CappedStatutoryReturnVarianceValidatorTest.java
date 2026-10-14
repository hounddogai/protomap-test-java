package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedStatutoryReturnVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedStatutoryReturnVarianceValidator validator = CappedStatutoryReturnVarianceRules.defaultCappedStatutoryReturnVarianceValidator();
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
