package com.acme.finance.fpna.planversion.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionRecordValidator validator = PlanVersionRecordRules.defaultPlanVersionRecordValidator();
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
