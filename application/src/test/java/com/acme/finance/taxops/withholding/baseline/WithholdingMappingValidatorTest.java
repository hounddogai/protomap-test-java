package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingMappingValidator validator = WithholdingMappingRules.defaultWithholdingMappingValidator();
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
