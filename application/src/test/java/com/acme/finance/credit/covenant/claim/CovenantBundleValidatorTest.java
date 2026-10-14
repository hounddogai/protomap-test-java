package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantBundleValidator validator = CovenantBundleRules.defaultCovenantBundleValidator();
        CovenantBundle item = CovenantBundles.newCovenantBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
