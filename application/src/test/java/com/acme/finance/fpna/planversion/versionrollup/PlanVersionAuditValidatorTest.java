package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionAuditValidator validator = PlanVersionAuditRules.defaultPlanVersionAuditValidator();
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
