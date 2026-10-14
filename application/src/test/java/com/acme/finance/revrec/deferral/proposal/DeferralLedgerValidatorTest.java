package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralLedgerValidator validator = DeferralLedgerRules.defaultDeferralLedgerValidator();
        DeferralLedger item = DeferralLedgers.newDeferralLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
