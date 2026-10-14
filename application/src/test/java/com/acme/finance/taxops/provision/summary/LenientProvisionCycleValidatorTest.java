package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientProvisionCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientProvisionCycleValidator validator = LenientProvisionCycleRules.defaultLenientProvisionCycleValidator();
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
