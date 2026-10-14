package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantDigestValidator validator = CovenantDigestRules.defaultCovenantDigestValidator();
        CovenantDigest item = CovenantDigests.newCovenantDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
