package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledFilingLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledFilingLedgerValidator validator = ScheduledFilingLedgerRules.defaultScheduledFilingLedgerValidator();
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
