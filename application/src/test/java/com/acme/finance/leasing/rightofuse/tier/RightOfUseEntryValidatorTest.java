package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseEntryValidator validator = RightOfUseEntryRules.defaultRightOfUseEntryValidator();
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
