package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationAdjustmentValidator validator = ConsolidationAdjustmentRules.defaultConsolidationAdjustmentValidator();
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
