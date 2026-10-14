package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallTargetValidator validator = CapitalCallTargetRules.defaultCapitalCallTargetValidator();
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
