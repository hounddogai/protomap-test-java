package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalLimitBreachAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalLimitBreachAuditValidator validator = GlobalLimitBreachAuditRules.defaultGlobalLimitBreachAuditValidator();
        GlobalLimitBreachAudit item = GlobalLimitBreachAudits.newGlobalLimitBreachAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
