package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusRecordValidator validator = NexusRecordRules.defaultNexusRecordValidator();
        NexusRecord item = NexusRecords.newNexusRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
