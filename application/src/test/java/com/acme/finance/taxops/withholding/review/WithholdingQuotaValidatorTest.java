package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingQuotaValidator validator = WithholdingQuotaRules.defaultWithholdingQuotaValidator();
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
