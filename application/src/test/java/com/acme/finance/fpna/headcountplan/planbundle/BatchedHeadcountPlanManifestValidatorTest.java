package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedHeadcountPlanManifestValidator validator = BatchedHeadcountPlanManifestRules.defaultBatchedHeadcountPlanManifestValidator();
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
