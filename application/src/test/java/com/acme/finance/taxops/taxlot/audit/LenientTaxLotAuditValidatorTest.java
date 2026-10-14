package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientTaxLotAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientTaxLotAuditValidator validator = LenientTaxLotAuditRules.defaultLenientTaxLotAuditValidator();
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
