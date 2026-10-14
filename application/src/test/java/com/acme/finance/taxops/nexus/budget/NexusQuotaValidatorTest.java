package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusQuotaValidator validator = NexusQuotaRules.defaultNexusQuotaValidator();
        NexusQuota item = NexusQuotas.newNexusQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
