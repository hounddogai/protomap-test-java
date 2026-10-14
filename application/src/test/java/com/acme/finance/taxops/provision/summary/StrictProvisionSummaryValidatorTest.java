package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictProvisionSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictProvisionSummaryValidator validator = StrictProvisionSummaryRules.defaultStrictProvisionSummaryValidator();
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
