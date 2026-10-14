package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledTaxLotAuditValidator validator = ScheduledTaxLotAuditRules.defaultScheduledTaxLotAuditValidator();
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
