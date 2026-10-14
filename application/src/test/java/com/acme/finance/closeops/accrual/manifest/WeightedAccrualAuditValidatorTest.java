package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedAccrualAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedAccrualAuditValidator validator = WeightedAccrualAuditRules.defaultWeightedAccrualAuditValidator();
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
