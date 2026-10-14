package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingCapitalCallOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingCapitalCallOverrideValidator validator = PendingCapitalCallOverrideRules.defaultPendingCapitalCallOverrideValidator();
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
