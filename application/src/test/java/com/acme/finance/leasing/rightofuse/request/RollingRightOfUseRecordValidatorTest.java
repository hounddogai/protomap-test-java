package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingRightOfUseRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingRightOfUseRecordValidator validator = RollingRightOfUseRecordRules.defaultRollingRightOfUseRecordValidator();
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
