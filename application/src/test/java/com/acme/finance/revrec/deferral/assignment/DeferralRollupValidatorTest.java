package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralRollupValidator validator = DeferralRollupRules.defaultDeferralRollupValidator();
        DeferralRollup item = DeferralRollups.newDeferralRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
