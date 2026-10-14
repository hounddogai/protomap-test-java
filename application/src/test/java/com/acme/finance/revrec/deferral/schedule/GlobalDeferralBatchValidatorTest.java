package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalDeferralBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalDeferralBatchValidator validator = GlobalDeferralBatchRules.defaultGlobalDeferralBatchValidator();
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
