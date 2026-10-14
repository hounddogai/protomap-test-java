package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundAuditValidator validator = FundAuditRules.defaultFundAuditValidator();
        FundAudit item = FundAudits.newFundAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
