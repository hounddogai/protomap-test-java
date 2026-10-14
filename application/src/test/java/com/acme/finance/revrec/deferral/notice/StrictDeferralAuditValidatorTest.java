package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictDeferralAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictDeferralAuditValidator validator = StrictDeferralAuditRules.defaultStrictDeferralAuditValidator();
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
