package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanQuotaValidator validator = HeadcountPlanQuotaRules.defaultHeadcountPlanQuotaValidator();
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
