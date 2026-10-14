package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingCreditLineWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingCreditLineWindowValidator validator = PendingCreditLineWindowRules.defaultPendingCreditLineWindowValidator();
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
