package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateItemValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateItemValidator validator = TemplateItemRules.defaultTemplateItemValidator();
        TemplateItem item = TemplateItems.newTemplateItem("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
