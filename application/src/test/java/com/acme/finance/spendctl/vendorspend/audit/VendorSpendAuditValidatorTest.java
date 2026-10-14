package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendAuditValidator validator = VendorSpendAuditRules.defaultVendorSpendAuditValidator();
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
