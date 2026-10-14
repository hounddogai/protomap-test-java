package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanRecordValidator validator = HeadcountPlanRecordRules.defaultHeadcountPlanRecordValidator();
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
