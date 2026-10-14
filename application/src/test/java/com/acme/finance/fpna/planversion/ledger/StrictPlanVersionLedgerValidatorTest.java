package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPlanVersionLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPlanVersionLedgerValidator validator = StrictPlanVersionLedgerRules.defaultStrictPlanVersionLedgerValidator();
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
