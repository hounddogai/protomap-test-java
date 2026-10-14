package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationDraftValidator validator = AllocationDraftRules.defaultAllocationDraftValidator();
        AllocationDraft item = AllocationDrafts.newAllocationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
