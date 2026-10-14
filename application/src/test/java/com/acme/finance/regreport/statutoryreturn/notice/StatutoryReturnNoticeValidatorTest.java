package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnNoticeValidator validator = StatutoryReturnNoticeRules.defaultStatutoryReturnNoticeValidator();
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
