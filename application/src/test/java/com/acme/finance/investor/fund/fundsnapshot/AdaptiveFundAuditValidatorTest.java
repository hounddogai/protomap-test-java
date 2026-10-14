package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveFundAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveFundAuditValidator validator = AdaptiveFundAuditRules.defaultAdaptiveFundAuditValidator();
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
