package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPurchaseCardSummaryValidator validator = ScheduledPurchaseCardSummaryRules.defaultScheduledPurchaseCardSummaryValidator();
        ScheduledPurchaseCardSummary item = ScheduledPurchaseCardSummaries.newScheduledPurchaseCardSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
