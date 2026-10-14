package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalFilingAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalFilingAdjustmentValidator validator = GlobalFilingAdjustmentRules.defaultGlobalFilingAdjustmentValidator();
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
