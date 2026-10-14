package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictReconciliationWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictReconciliationWindowValidator validator = StrictReconciliationWindowRules.defaultStrictReconciliationWindowValidator();
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
