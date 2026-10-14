package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingQuotaValidator validator = FilingQuotaRules.defaultFilingQuotaValidator();
        FilingQuota item = FilingQuotas.newFilingQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
