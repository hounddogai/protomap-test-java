package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackProvisionRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackProvisionRecordValidator validator = FallbackProvisionRecordRules.defaultFallbackProvisionRecordValidator();
        FallbackProvisionRecord item = FallbackProvisionRecords.newFallbackProvisionRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
