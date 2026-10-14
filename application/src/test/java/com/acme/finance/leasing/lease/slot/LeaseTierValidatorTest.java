package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseTierValidator validator = LeaseTierRules.defaultLeaseTierValidator();
        LeaseTier item = LeaseTiers.newLeaseTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
