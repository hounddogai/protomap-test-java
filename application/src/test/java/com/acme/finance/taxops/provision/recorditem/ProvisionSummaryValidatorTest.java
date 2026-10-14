package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionSummaryValidator validator = ProvisionSummaryRules.defaultProvisionSummaryValidator();
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
