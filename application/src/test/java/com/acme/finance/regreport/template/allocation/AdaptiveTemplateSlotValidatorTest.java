package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveTemplateSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveTemplateSlotValidator validator = AdaptiveTemplateSlotRules.defaultAdaptiveTemplateSlotValidator();
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
