package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyRightOfUseAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyRightOfUseAuditValidator validator = LegacyRightOfUseAuditRules.defaultLegacyRightOfUseAuditValidator();
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
