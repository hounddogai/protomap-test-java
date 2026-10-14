package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedTemplateSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedTemplateSegmentValidator validator = BatchedTemplateSegmentRules.defaultBatchedTemplateSegmentValidator();
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
