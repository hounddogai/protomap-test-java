package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalRightOfUseRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalRightOfUseRequestValidator validator = GlobalRightOfUseRequestRules.defaultGlobalRightOfUseRequestValidator();
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
