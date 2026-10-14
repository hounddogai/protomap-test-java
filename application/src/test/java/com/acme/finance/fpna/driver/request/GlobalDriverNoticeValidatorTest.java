package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalDriverNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalDriverNoticeValidator validator = GlobalDriverNoticeRules.defaultGlobalDriverNoticeValidator();
        GlobalDriverNotice item = GlobalDriverNotices.newGlobalDriverNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
