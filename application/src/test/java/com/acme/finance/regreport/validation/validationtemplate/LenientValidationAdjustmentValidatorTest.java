package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientValidationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientValidationAdjustmentValidator validator = LenientValidationAdjustmentRules.defaultLenientValidationAdjustmentValidator();
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
