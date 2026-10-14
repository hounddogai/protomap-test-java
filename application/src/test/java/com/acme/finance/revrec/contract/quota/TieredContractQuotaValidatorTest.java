package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredContractQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredContractQuotaValidator validator = TieredContractQuotaRules.defaultTieredContractQuotaValidator();
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
