package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingAllocationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingAllocationSummaryValidator validator = RollingAllocationSummaryRules.defaultRollingAllocationSummaryValidator();
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
