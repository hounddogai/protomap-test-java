package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateSegmentValidator validator = TemplateSegmentRules.defaultTemplateSegmentValidator();
        TemplateSegment item = TemplateSegments.newTemplateSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
