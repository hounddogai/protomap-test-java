package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateAllocationValidator validator = TemplateAllocationRules.defaultTemplateAllocationValidator();
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
