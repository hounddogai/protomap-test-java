package com.acme.finance.spendctl.spendlimit.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitCheckpoint item = SpendLimitCheckpoints.newSpendLimitCheckpoint("code-625", "title-272");
        SpendLimitCheckpointView view = SpendLimitCheckpointViews.toSpendLimitCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitCheckpointViews.toSpendLimitCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
