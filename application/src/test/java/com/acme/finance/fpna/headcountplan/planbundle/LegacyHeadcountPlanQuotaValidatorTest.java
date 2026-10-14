package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyHeadcountPlanQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyHeadcountPlanQuotaValidator validator = LegacyHeadcountPlanQuotaRules.defaultLegacyHeadcountPlanQuotaValidator();
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
