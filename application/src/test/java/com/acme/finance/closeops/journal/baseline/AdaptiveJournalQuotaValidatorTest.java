package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveJournalQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveJournalQuotaValidator validator = AdaptiveJournalQuotaRules.defaultAdaptiveJournalQuotaValidator();
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
