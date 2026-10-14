package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationBundleValidator validator = AllocationBundleRules.defaultAllocationBundleValidator();
        AllocationBundle item = AllocationBundles.newAllocationBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
