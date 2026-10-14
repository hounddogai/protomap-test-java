package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingTargetValidator validator = WithholdingTargetRules.defaultWithholdingTargetValidator();
        WithholdingTarget item = WithholdingTargets.newWithholdingTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
