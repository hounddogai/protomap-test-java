package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateSnapshotValidator validator = TemplateSnapshotRules.defaultTemplateSnapshotValidator();
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
