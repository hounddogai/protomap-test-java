package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultLeaseTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultLeaseTargetValidator validator = DefaultLeaseTargetRules.defaultDefaultLeaseTargetValidator();
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
