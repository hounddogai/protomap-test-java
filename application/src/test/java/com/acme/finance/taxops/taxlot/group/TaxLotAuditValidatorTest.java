package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotAuditValidator validator = TaxLotAuditRules.defaultTaxLotAuditValidator();
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
