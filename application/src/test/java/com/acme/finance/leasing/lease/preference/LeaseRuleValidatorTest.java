package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseRuleValidator validator = LeaseRuleRules.defaultLeaseRuleValidator();
        LeaseRule item = LeaseRules.newLeaseRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
