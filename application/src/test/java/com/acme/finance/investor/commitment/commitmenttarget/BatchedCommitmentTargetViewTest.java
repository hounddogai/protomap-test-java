package com.acme.finance.investor.commitment.commitmenttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedCommitmentTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedCommitmentTarget item = BatchedCommitmentTargets.newBatchedCommitmentTarget("code-259", "title-468");
        BatchedCommitmentTargetView view = BatchedCommitmentTargetViews.toBatchedCommitmentTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedCommitmentTargetViews.toBatchedCommitmentTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
