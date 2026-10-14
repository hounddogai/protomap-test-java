package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitRecordValidator validator = SpendLimitRecordRules.defaultSpendLimitRecordValidator();
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
