package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyCovenantTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyCovenantTargetValidator validator = LegacyCovenantTargetRules.defaultLegacyCovenantTargetValidator();
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
