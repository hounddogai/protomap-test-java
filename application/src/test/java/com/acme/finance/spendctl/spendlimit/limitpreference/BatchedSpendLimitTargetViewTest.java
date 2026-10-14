package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedSpendLimitTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("code-389", "title-573");
        BatchedSpendLimitTargetView view = BatchedSpendLimitTargetViews.toBatchedSpendLimitTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedSpendLimitTargetViews.toBatchedSpendLimitTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
