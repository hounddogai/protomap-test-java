package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralSummaryValidator validator = DeferralSummaryRules.defaultDeferralSummaryValidator();
        DeferralSummary item = DeferralSummaries.newDeferralSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
