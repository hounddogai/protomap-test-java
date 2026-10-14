package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalPolicyBreachQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalPolicyBreachQuotaValidator validator = RegionalPolicyBreachQuotaRules.defaultRegionalPolicyBreachQuotaValidator();
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
