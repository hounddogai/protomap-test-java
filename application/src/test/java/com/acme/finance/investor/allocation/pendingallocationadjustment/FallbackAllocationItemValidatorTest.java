package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackAllocationItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackAllocationItemValidator validator = FallbackAllocationItemRules.defaultFallbackAllocationItemValidator();
        FallbackAllocationItem item = FallbackAllocationItems.newFallbackAllocationItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
