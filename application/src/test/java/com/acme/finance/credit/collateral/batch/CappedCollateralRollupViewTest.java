package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedCollateralRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedCollateralRollup item = CappedCollateralRollups.newCappedCollateralRollup("code-119", "label-959");
        CappedCollateralRollupView view = CappedCollateralRollupViews.toCappedCollateralRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedCollateralRollupViews.toCappedCollateralRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
