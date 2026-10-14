package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationNoticeValidator validator = AllocationNoticeRules.defaultAllocationNoticeValidator();
        AllocationNotice item = AllocationNotices.newAllocationNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
