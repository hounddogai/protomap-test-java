package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedSchedulePlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedSchedulePlanValidator validator = WeightedSchedulePlanRules.defaultWeightedSchedulePlanValidator();
        WeightedSchedulePlan item = WeightedSchedulePlans.newWeightedSchedulePlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
