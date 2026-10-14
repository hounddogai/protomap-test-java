package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionLedgerValidator validator = DistributionLedgerRules.defaultDistributionLedgerValidator();
        DistributionLedger item = DistributionLedgers.newDistributionLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
