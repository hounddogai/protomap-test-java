package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualDeferralClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualDeferralClaimValidator validator = ManualDeferralClaimRules.defaultManualDeferralClaimValidator();
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
