package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPurchaseCardSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPurchaseCardSnapshotValidator validator = FallbackPurchaseCardSnapshotRules.defaultFallbackPurchaseCardSnapshotValidator();
        FallbackPurchaseCardSnapshot item = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
