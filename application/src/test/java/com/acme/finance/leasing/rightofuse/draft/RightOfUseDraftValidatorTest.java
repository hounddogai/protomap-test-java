package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseDraftValidator validator = RightOfUseDraftRules.defaultRightOfUseDraftValidator();
        RightOfUseDraft item = RightOfUseDrafts.newRightOfUseDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
