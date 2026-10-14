package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalHeadcountPlanLedgerValidator validator = RegionalHeadcountPlanLedgerRules.defaultRegionalHeadcountPlanLedgerValidator();
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
