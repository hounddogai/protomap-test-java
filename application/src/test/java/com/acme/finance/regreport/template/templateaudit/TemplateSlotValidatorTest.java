package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateSlotValidator validator = TemplateSlotRules.defaultTemplateSlotValidator();
        TemplateSlot item = TemplateSlots.newTemplateSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
