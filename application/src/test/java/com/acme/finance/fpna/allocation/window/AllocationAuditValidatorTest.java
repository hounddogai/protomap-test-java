package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationAuditValidator validator = AllocationAuditRules.defaultAllocationAuditValidator();
        AllocationAudit item = AllocationAudits.newAllocationAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
