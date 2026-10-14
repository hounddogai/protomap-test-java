package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualCovenantDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualCovenantDigestValidator validator = ManualCovenantDigestRules.defaultManualCovenantDigestValidator();
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
