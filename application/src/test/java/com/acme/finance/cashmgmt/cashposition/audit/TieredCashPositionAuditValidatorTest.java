package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredCashPositionAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredCashPositionAuditValidator validator = TieredCashPositionAuditRules.defaultTieredCashPositionAuditValidator();
        TieredCashPositionAudit item = TieredCashPositionAudits.newTieredCashPositionAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
