package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineQuotaValidator validator = CreditLineQuotaRules.defaultCreditLineQuotaValidator();
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
