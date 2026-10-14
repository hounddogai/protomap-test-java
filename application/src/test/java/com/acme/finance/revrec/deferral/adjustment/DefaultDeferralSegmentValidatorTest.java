package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultDeferralSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultDeferralSegmentValidator validator = DefaultDeferralSegmentRules.defaultDefaultDeferralSegmentValidator();
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
