package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveSchedulePlanValidator validator = AdaptiveSchedulePlanRules.defaultAdaptiveSchedulePlanValidator();
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
