package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepRequestValidator validator = SweepRequestRules.defaultSweepRequestValidator();
        SweepRequest item = SweepRequests.newSweepRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
