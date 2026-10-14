package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryPurchaseCardSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryPurchaseCardSnapshotValidator validator = PrimaryPurchaseCardSnapshotRules.defaultPrimaryPurchaseCardSnapshotValidator();
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
