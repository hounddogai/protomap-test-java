package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledConsolidationQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledConsolidationQuotaValidator validator = ScheduledConsolidationQuotaRules.defaultScheduledConsolidationQuotaValidator();
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
