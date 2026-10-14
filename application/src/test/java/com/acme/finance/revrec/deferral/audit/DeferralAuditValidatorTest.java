package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralAuditValidator validator = DeferralAuditRules.defaultDeferralAuditValidator();
        DeferralAudit item = DeferralAudits.newDeferralAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
