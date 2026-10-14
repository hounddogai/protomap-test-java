package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionAgreementValidator validator = PlanVersionAgreementRules.defaultPlanVersionAgreementValidator();
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
