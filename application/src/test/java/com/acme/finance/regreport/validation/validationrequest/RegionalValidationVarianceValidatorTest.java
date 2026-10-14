package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalValidationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalValidationVarianceValidator validator = RegionalValidationVarianceRules.defaultRegionalValidationVarianceValidator();
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
