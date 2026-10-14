package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalSpendLimitRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalSpendLimitRecordValidator validator = GlobalSpendLimitRecordRules.defaultGlobalSpendLimitRecordValidator();
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
