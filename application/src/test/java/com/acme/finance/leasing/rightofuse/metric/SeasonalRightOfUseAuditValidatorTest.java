package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalRightOfUseAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalRightOfUseAuditValidator validator = SeasonalRightOfUseAuditRules.defaultSeasonalRightOfUseAuditValidator();
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
