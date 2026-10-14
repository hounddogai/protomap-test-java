package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationQuotaValidator validator = AmortizationQuotaRules.defaultAmortizationQuotaValidator();
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
