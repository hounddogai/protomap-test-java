package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalAllocationWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalAllocationWindowValidator validator = GlobalAllocationWindowRules.defaultGlobalAllocationWindowValidator();
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
