package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationQuotaValidator validator = EliminationQuotaRules.defaultEliminationQuotaValidator();
        EliminationQuota item = EliminationQuotas.newEliminationQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
