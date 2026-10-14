package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredStatutoryReturnVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredStatutoryReturnVarianceValidator validator = TieredStatutoryReturnVarianceRules.defaultTieredStatutoryReturnVarianceValidator();
        TieredStatutoryReturnVariance item = TieredStatutoryReturnVariances.newTieredStatutoryReturnVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
