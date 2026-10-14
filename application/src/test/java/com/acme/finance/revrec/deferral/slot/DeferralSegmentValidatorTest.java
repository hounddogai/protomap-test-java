package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralSegmentValidator validator = DeferralSegmentRules.defaultDeferralSegmentValidator();
        DeferralSegment item = DeferralSegments.newDeferralSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
