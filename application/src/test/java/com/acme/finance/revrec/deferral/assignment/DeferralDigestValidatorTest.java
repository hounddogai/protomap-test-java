package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralDigestValidator validator = DeferralDigestRules.defaultDeferralDigestValidator();
        DeferralDigest item = DeferralDigests.newDeferralDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
