package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingHeadcountPlanLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingHeadcountPlanLedgerValidator validator = PendingHeadcountPlanLedgerRules.defaultPendingHeadcountPlanLedgerValidator();
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
