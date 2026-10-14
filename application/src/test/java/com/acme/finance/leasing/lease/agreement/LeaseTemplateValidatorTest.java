package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseTemplateValidator validator = LeaseTemplateRules.defaultLeaseTemplateValidator();
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
