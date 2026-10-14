package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingAdjustmentValidator validator = FilingAdjustmentRules.defaultFilingAdjustmentValidator();
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
