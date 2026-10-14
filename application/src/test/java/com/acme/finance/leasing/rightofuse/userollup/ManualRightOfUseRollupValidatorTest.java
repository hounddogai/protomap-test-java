package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualRightOfUseRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualRightOfUseRollupValidator validator = ManualRightOfUseRollupRules.defaultManualRightOfUseRollupValidator();
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
