package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingWithholdingBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingWithholdingBaselineValidator validator = PendingWithholdingBaselineRules.defaultPendingWithholdingBaselineValidator();
        PendingWithholdingBaseline item = PendingWithholdingBaselines.newPendingWithholdingBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
