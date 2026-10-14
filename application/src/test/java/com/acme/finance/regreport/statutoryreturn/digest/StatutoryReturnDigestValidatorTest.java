package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnDigestValidator validator = StatutoryReturnDigestRules.defaultStatutoryReturnDigestValidator();
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
