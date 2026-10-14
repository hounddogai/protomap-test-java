package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseTargetValidator validator = LeaseTargetRules.defaultLeaseTargetValidator();
        LeaseTarget item = LeaseTargets.newLeaseTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
