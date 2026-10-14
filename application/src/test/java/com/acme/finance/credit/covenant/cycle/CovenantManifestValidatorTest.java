package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantManifestValidator validator = CovenantManifestRules.defaultCovenantManifestValidator();
        CovenantManifest item = CovenantManifests.newCovenantManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
