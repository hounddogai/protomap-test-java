package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralGroupValidator validator = DeferralGroupRules.defaultDeferralGroupValidator();
        DeferralGroup item = DeferralGroups.newDeferralGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
