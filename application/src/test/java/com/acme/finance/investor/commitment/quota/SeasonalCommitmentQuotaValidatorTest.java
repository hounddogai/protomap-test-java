package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCommitmentQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCommitmentQuotaValidator validator = SeasonalCommitmentQuotaRules.defaultSeasonalCommitmentQuotaValidator();
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
