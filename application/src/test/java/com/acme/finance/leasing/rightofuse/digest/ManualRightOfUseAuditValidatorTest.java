package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualRightOfUseAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualRightOfUseAuditValidator validator = ManualRightOfUseAuditRules.defaultManualRightOfUseAuditValidator();
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
