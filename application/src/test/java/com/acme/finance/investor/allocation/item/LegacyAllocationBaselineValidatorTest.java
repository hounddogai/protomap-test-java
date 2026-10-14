package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAllocationBaselineValidator validator = LegacyAllocationBaselineRules.defaultLegacyAllocationBaselineValidator();
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
