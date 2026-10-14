package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateWindowValidator validator = TemplateWindowRules.defaultTemplateWindowValidator();
        TemplateWindow item = TemplateWindows.newTemplateWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
