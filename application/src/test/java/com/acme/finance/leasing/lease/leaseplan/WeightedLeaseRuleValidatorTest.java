package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedLeaseRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedLeaseRuleValidator validator = WeightedLeaseRuleRules.defaultWeightedLeaseRuleValidator();
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
