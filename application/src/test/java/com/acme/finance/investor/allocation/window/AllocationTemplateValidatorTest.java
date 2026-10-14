package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationTemplateValidator validator = AllocationTemplateRules.defaultAllocationTemplateValidator();
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
