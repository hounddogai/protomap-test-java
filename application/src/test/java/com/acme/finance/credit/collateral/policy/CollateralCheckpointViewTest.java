package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CollateralCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CollateralCheckpoint item = CollateralCheckpoints.newCollateralCheckpoint("code-348", "name-615");
        CollateralCheckpointView view = CollateralCheckpointViews.toCollateralCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CollateralCheckpointViews.toCollateralCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
