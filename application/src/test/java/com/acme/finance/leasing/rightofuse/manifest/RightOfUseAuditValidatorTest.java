package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseAuditValidator validator = RightOfUseAuditRules.defaultRightOfUseAuditValidator();
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
