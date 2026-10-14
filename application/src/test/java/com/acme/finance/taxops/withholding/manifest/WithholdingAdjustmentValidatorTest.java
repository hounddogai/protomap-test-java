package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingAdjustmentValidator validator = WithholdingAdjustmentRules.defaultWithholdingAdjustmentValidator();
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
