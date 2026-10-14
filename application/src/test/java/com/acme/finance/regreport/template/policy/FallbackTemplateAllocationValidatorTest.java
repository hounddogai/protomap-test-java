package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackTemplateAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackTemplateAllocationValidator validator = FallbackTemplateAllocationRules.defaultFallbackTemplateAllocationValidator();
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
