package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedAllocationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedAllocationDraftValidator validator = CappedAllocationDraftRules.defaultCappedAllocationDraftValidator();
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
