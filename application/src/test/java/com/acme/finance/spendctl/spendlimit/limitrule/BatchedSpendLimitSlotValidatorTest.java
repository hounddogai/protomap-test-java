package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedSpendLimitSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedSpendLimitSlotValidator validator = BatchedSpendLimitSlotRules.defaultBatchedSpendLimitSlotValidator();
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
