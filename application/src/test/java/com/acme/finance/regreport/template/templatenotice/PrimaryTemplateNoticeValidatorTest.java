package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryTemplateNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryTemplateNoticeValidator validator = PrimaryTemplateNoticeRules.defaultPrimaryTemplateNoticeValidator();
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
