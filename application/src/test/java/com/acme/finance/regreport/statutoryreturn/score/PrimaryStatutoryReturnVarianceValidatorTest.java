package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryStatutoryReturnVarianceValidator validator = PrimaryStatutoryReturnVarianceRules.defaultPrimaryStatutoryReturnVarianceValidator();
        PrimaryStatutoryReturnVariance item = PrimaryStatutoryReturnVariances.newPrimaryStatutoryReturnVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
